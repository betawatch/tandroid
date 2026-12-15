package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class MP4Builder {
    private boolean splitMdat;
    private boolean wasFirstVideoFrame;
    private InterleaveChunkMdat mdat = null;
    private Mp4Movie currentMp4Movie = null;
    private FileOutputStream fos = null;
    private FileChannel fc = null;
    private long dataOffset = 0;
    private long wroteSinceLastMdat = 0;
    private boolean writeNewMdat = true;
    private HashMap<Track, long[]> track2SampleSizes = new HashMap<>();
    private ByteBuffer sizeBuffer = null;
    private boolean allowSyncFiles = true;

    private void flushCurrentMdat() {
        long position = this.fc.position();
        this.fc.position(this.mdat.getOffset());
        this.mdat.getBox(this.fc);
        this.fc.position(position);
        this.mdat.setDataOffset(0L);
        this.mdat.setContentSize(0L);
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, y1a y1aVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        vt2 vt2Var = null;
        for (int i : sampleCompositions) {
            if (vt2Var == null || vt2Var.b != i) {
                vt2Var = new vt2(1, i);
                arrayList.add(vt2Var);
            } else {
                vt2Var.a++;
            }
        }
        wt2 wt2Var = new wt2("ctts");
        wt2Var.e = Collections.EMPTY_LIST;
        ds1.s(rb4.c(wt2.f, wt2Var, wt2Var, arrayList));
        wt2Var.e = arrayList;
        y1aVar.a(wt2Var);
    }

    public ih4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        ih4 ih4Var = new ih4("ftyp");
        List list = Collections.EMPTY_LIST;
        ih4Var.a = "isom";
        ih4Var.b = 512L;
        ih4Var.c = linkedList;
        return ih4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        ih4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public bo7 createMovieBox(Mp4Movie mp4Movie) {
        bo7 bo7Var = new bo7("moov");
        co7 co7Var = new co7("mvhd");
        co7Var.r = 1.0d;
        co7Var.s = 1.0f;
        gs6 gs6Var = gs6.j;
        co7Var.w = gs6Var;
        Date date = new Date();
        ds1.s(rb4.c(co7.R, co7Var, co7Var, date));
        co7Var.e = date;
        long j = 4294967296L;
        if (zse.a(date) >= 4294967296L) {
            co7Var.h();
        }
        Date date2 = new Date();
        ds1.s(rb4.c(co7.S, co7Var, co7Var, date2));
        co7Var.f = date2;
        if (zse.a(date2) >= 4294967296L) {
            co7Var.h();
        }
        ds1.s(rb4.c(co7.V, co7Var, co7Var, gs6Var));
        co7Var.w = gs6Var;
        long timescale = getTimescale(mp4Movie);
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        long j2 = 0;
        int i2 = 0;
        while (i2 < size) {
            Track track = tracks.get(i2);
            i2++;
            Track track2 = track;
            track2.prepare();
            long j3 = j;
            long duration = (track2.getDuration() * timescale) / track2.getTimeScale();
            if (duration > j2) {
                j2 = duration;
            }
            j = j3;
        }
        long j4 = j;
        ds1.s(rb4.c(co7.U, co7Var, co7Var, new Long(j2)));
        co7Var.n = j2;
        if (j2 >= j4) {
            co7Var.h();
        }
        ds1.s(rb4.c(co7.T, co7Var, co7Var, new Long(timescale)));
        co7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        ds1.s(rb4.c(co7.W, co7Var, co7Var, new Long(size2)));
        co7Var.x = size2;
        bo7Var.a(co7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            bo7Var.a(createTrackBox(track3, mp4Movie));
        }
        return bo7Var;
    }

    public zz0 createStbl(Track track) {
        y1a y1aVar = new y1a("stbl");
        createStsd(track, y1aVar);
        createStts(track, y1aVar);
        createCtts(track, y1aVar);
        createStss(track, y1aVar);
        createStsc(track, y1aVar);
        createStsz(track, y1aVar);
        createStco(track, y1aVar);
        return y1aVar;
    }

    public void createStco(Track track, y1a y1aVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Sample> samples = track.getSamples();
        int size = samples.size();
        long j = -1;
        int i = 0;
        while (i < size) {
            Sample sample = samples.get(i);
            i++;
            Sample sample2 = sample;
            long offset = sample2.getOffset();
            if (j != -1 && j != offset) {
                j = -1;
            }
            if (j == -1) {
                arrayList.add(Long.valueOf(offset));
            }
            j = sample2.getSize() + offset;
        }
        long[] jArr = new long[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jArr[i2] = ((Long) arrayList.get(i2)).longValue();
        }
        jab jabVar = new jab("stco");
        jabVar.f = new long[0];
        ds1.s(rb4.c(jab.n, jabVar, jabVar, jArr));
        jabVar.f = jArr;
        y1aVar.a(jabVar);
    }

    public void createStsc(Track track, y1a y1aVar) {
        a2a a2aVar = new a2a("stsc");
        a2aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        ds1.s(rb4.c(a2a.h, a2aVar, a2aVar, linkedList));
        a2aVar.e = linkedList;
        int size = track.getSamples().size();
        int i = -1;
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Sample sample = track.getSamples().get(i4);
            long size2 = sample.getSize() + sample.getOffset();
            i3++;
            if (i4 == size - 1 || size2 != track.getSamples().get(i4 + 1).getOffset()) {
                if (i != i3) {
                    ds1.s(rb4.b(a2a.f, a2aVar, a2aVar));
                    a2aVar.e.add(new z1a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        y1aVar.a(a2aVar);
    }

    public void createStsd(Track track, y1a y1aVar) {
        y1aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, y1a y1aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        qqb qqbVar = new qqb("stss");
        ds1.s(rb4.c(qqb.h, qqbVar, qqbVar, syncSamples));
        qqbVar.e = syncSamples;
        y1aVar.a(qqbVar);
    }

    public void createStsz(Track track, y1a y1aVar) {
        w1a w1aVar = new w1a("stsz");
        w1aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        ds1.s(rb4.c(w1a.s, w1aVar, w1aVar, jArr));
        w1aVar.f = jArr;
        y1aVar.a(w1aVar);
    }

    public void createStts(Track track, y1a y1aVar) {
        ArrayList arrayList = new ArrayList();
        a2c a2cVar = null;
        for (long j : track.getSampleDurations()) {
            if (a2cVar == null || a2cVar.b != j) {
                a2cVar = new a2c(1L, j);
                arrayList.add(a2cVar);
            } else {
                a2cVar.a++;
            }
        }
        b2c b2cVar = new b2c("stts");
        b2cVar.e = Collections.EMPTY_LIST;
        ds1.s(rb4.c(b2c.f, b2cVar, b2cVar, arrayList));
        b2cVar.e = arrayList;
        y1aVar.a(b2cVar);
    }

    public wbc createTrackBox(Track track, Mp4Movie mp4Movie) {
        wbc wbcVar = new wbc("trak");
        bcc bccVar = new bcc("tkhd");
        gs6 gs6Var = gs6.j;
        bccVar.x = gs6Var;
        zha c = rb4.c(bcc.a0, bccVar, bccVar, new Boolean(true));
        bl9.a().getClass();
        bl9.b(c);
        bccVar.g(bccVar.d() | 1);
        zha c2 = rb4.c(bcc.b0, bccVar, bccVar, new Boolean(true));
        bl9.a().getClass();
        bl9.b(c2);
        bccVar.g(bccVar.d() | 2);
        zha c3 = rb4.c(bcc.c0, bccVar, bccVar, new Boolean(true));
        bl9.a().getClass();
        bl9.b(c3);
        bccVar.g(bccVar.d() | 4);
        if (track.isAudio()) {
            ds1.s(rb4.c(bcc.X, bccVar, bccVar, gs6Var));
            bccVar.x = gs6Var;
        } else {
            gs6 matrix = mp4Movie.getMatrix();
            ds1.s(rb4.c(bcc.X, bccVar, bccVar, matrix));
            bccVar.x = matrix;
        }
        ds1.s(rb4.c(bcc.V, bccVar, bccVar, new Integer(0)));
        bccVar.s = 0;
        Date creationTime = track.getCreationTime();
        ds1.s(rb4.c(bcc.Q, bccVar, bccVar, creationTime));
        bccVar.e = creationTime;
        if (zse.a(creationTime) >= 4294967296L) {
            bccVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        ds1.s(rb4.c(bcc.T, bccVar, bccVar, new Long(timescale)));
        bccVar.n = timescale;
        if (timescale >= 4294967296L) {
            bccVar.g(1);
        }
        double height = track.getHeight();
        ds1.s(rb4.c(bcc.Z, bccVar, bccVar, new Double(height)));
        bccVar.E = height;
        double width = track.getWidth();
        ds1.s(rb4.c(bcc.Y, bccVar, bccVar, new Double(width)));
        bccVar.y = width;
        ds1.s(rb4.c(bcc.U, bccVar, bccVar, new Integer(0)));
        bccVar.r = 0;
        Date date = new Date();
        ds1.s(rb4.c(bcc.R, bccVar, bccVar, date));
        bccVar.f = date;
        if (zse.a(date) >= 4294967296L) {
            bccVar.h();
        }
        long trackId = track.getTrackId() + 1;
        ds1.s(rb4.c(bcc.S, bccVar, bccVar, new Long(trackId)));
        bccVar.h = trackId;
        float volume = track.getVolume();
        ds1.s(rb4.c(bcc.W, bccVar, bccVar, new Float(volume)));
        bccVar.w = volume;
        wbcVar.a(bccVar);
        q93 q93Var = new q93("mdia", (byte) 2);
        wbcVar.a(q93Var);
        vy6 vy6Var = new vy6("mdhd");
        vy6Var.e = new Date();
        vy6Var.f = new Date();
        vy6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        ds1.s(rb4.c(vy6.F, vy6Var, vy6Var, creationTime2));
        vy6Var.e = creationTime2;
        long duration = track.getDuration();
        ds1.s(rb4.c(vy6.H, vy6Var, vy6Var, new Long(duration)));
        vy6Var.n = duration;
        long timeScale = track.getTimeScale();
        ds1.s(rb4.c(vy6.G, vy6Var, vy6Var, new Long(timeScale)));
        vy6Var.h = timeScale;
        ds1.s(rb4.c(vy6.I, vy6Var, vy6Var, "eng"));
        vy6Var.r = "eng";
        q93Var.a(vy6Var);
        sk5 sk5Var = new sk5("hdlr");
        sk5Var.f = null;
        sk5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        ds1.s(rb4.c(sk5.y, sk5Var, sk5Var, str));
        sk5Var.f = str;
        String handler = track.getHandler();
        ds1.s(rb4.c(sk5.E, sk5Var, sk5Var, handler));
        sk5Var.e = handler;
        q93Var.a(sk5Var);
        q93 q93Var2 = new q93("minf", (byte) 3);
        q93Var2.a(track.getMediaHeaderBox());
        q93 q93Var3 = new q93("dinf", (byte) 0);
        q93 q93Var4 = new q93("dref", (byte) 1);
        q93Var3.a(q93Var4);
        p93 p93Var = new p93("url ");
        p93Var.g(1);
        q93Var4.a(p93Var);
        q93Var2.a(q93Var3);
        q93Var2.a(createStbl(track));
        q93Var.a(q93Var2);
        return wbcVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        this.fos.flush();
        long position = this.fc.position();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        bm.E(this.currentMp4Movie.getCacheFile(), file);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                channel.position(position);
                if (this.mdat.getContentSize() != 0) {
                    channel.position(this.mdat.getOffset());
                    this.mdat.getBox(channel);
                    channel.position(position);
                }
                this.track2SampleSizes.clear();
                ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
                int size = tracks.size();
                int i = 0;
                while (i < size) {
                    Track track = tracks.get(i);
                    i++;
                    Track track2 = track;
                    ArrayList<Sample> samples = track2.getSamples();
                    int size2 = samples.size();
                    long[] jArr = new long[size2];
                    for (int i2 = 0; i2 < size2; i2++) {
                        jArr[i2] = samples.get(i2).getSize();
                    }
                    this.track2SampleSizes.put(track2, jArr);
                }
                createMovieBox(this.currentMp4Movie).getBox(channel);
                channel.close();
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public long getLastFrameTimestamp(int i) {
        return this.currentMp4Movie.getLastFrameTimestamp(i);
    }

    public long getTimescale(Mp4Movie mp4Movie) {
        long timeScale = !mp4Movie.getTracks().isEmpty() ? mp4Movie.getTracks().iterator().next().getTimeScale() : 0L;
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            timeScale = gcd(track.getTimeScale(), timeScale);
        }
        return timeScale;
    }

    public void setAllowSyncFiles(boolean z) {
        this.allowSyncFiles = z;
    }

    public long writeSampleData(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z) {
        boolean z2;
        if (this.writeNewMdat) {
            this.mdat.setContentSize(0L);
            this.mdat.getBox(this.fc);
            this.mdat.setDataOffset(this.dataOffset);
            this.dataOffset += 16;
            this.wroteSinceLastMdat += 16;
            this.writeNewMdat = false;
        }
        InterleaveChunkMdat interleaveChunkMdat = this.mdat;
        interleaveChunkMdat.setContentSize(interleaveChunkMdat.getContentSize() + bufferInfo.size);
        long j = this.wroteSinceLastMdat + bufferInfo.size;
        this.wroteSinceLastMdat = j;
        if (j >= 32768) {
            z2 = true;
            if (this.splitMdat) {
                flushCurrentMdat();
                this.writeNewMdat = true;
            }
            this.wroteSinceLastMdat = 0L;
        } else {
            z2 = false;
        }
        this.currentMp4Movie.addSample(i, this.dataOffset, bufferInfo);
        if (z) {
            this.sizeBuffer.position(0);
            this.sizeBuffer.putInt(bufferInfo.size - 4);
            this.sizeBuffer.position(0);
            this.fc.write(this.sizeBuffer);
            byteBuffer.position(bufferInfo.offset + 4);
        } else {
            byteBuffer.position(bufferInfo.offset);
        }
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        this.fc.write(byteBuffer);
        this.dataOffset += bufferInfo.size;
        if (!z2) {
            return 0L;
        }
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        return this.fc.position();
    }

    /* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
    private static class InterleaveChunkMdat implements zz0 {
        private long contentSize;
        private long dataOffset;
        private gy2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // zz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(b06.d("mdat"));
            if (isSmallBox(size)) {
                allocate.put(new byte[8]);
            } else {
                allocate.putLong(size);
            }
            allocate.rewind();
            writableByteChannel.write(allocate);
        }

        public long getContentSize() {
            return this.contentSize;
        }

        public long getOffset() {
            return this.dataOffset;
        }

        @Override // zz0
        public gy2 getParent() {
            return this.parent;
        }

        @Override // zz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // zz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // zz0
        public void setParent(gy2 gy2Var) {
            this.parent = gy2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(ba3 ba3Var, ByteBuffer byteBuffer, long j, h01 h01Var) {
        }
    }

    public void createSidx(Track track, y1a y1aVar) {
    }

    public void finishMovie() {
        if (this.mdat.getContentSize() != 0) {
            flushCurrentMdat();
        }
        ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            Track track2 = track;
            ArrayList<Sample> samples = track2.getSamples();
            int size2 = samples.size();
            long[] jArr = new long[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                jArr[i2] = samples.get(i2).getSize();
            }
            this.track2SampleSizes.put(track2, jArr);
        }
        createMovieBox(this.currentMp4Movie).getBox(this.fc);
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}
