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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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

    public void createCtts(Track track, v1a v1aVar) {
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
        ds1.s(pb4.c(wt2.f, wt2Var, wt2Var, arrayList));
        wt2Var.e = arrayList;
        v1aVar.a(wt2Var);
    }

    public gh4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        gh4 gh4Var = new gh4("ftyp");
        List list = Collections.EMPTY_LIST;
        gh4Var.a = "isom";
        gh4Var.b = 512L;
        gh4Var.c = linkedList;
        return gh4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        gh4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public yn7 createMovieBox(Mp4Movie mp4Movie) {
        yn7 yn7Var = new yn7("moov");
        zn7 zn7Var = new zn7("mvhd");
        zn7Var.r = 1.0d;
        zn7Var.s = 1.0f;
        es6 es6Var = es6.j;
        zn7Var.w = es6Var;
        Date date = new Date();
        ds1.s(pb4.c(zn7.R, zn7Var, zn7Var, date));
        zn7Var.e = date;
        long j = 4294967296L;
        if (pse.a(date) >= 4294967296L) {
            zn7Var.h();
        }
        Date date2 = new Date();
        ds1.s(pb4.c(zn7.S, zn7Var, zn7Var, date2));
        zn7Var.f = date2;
        if (pse.a(date2) >= 4294967296L) {
            zn7Var.h();
        }
        ds1.s(pb4.c(zn7.V, zn7Var, zn7Var, es6Var));
        zn7Var.w = es6Var;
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
        ds1.s(pb4.c(zn7.U, zn7Var, zn7Var, new Long(j2)));
        zn7Var.n = j2;
        if (j2 >= j4) {
            zn7Var.h();
        }
        ds1.s(pb4.c(zn7.T, zn7Var, zn7Var, new Long(timescale)));
        zn7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        ds1.s(pb4.c(zn7.W, zn7Var, zn7Var, new Long(size2)));
        zn7Var.x = size2;
        yn7Var.a(zn7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            yn7Var.a(createTrackBox(track3, mp4Movie));
        }
        return yn7Var;
    }

    public zz0 createStbl(Track track) {
        v1a v1aVar = new v1a("stbl");
        createStsd(track, v1aVar);
        createStts(track, v1aVar);
        createCtts(track, v1aVar);
        createStss(track, v1aVar);
        createStsc(track, v1aVar);
        createStsz(track, v1aVar);
        createStco(track, v1aVar);
        return v1aVar;
    }

    public void createStco(Track track, v1a v1aVar) {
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
        gab gabVar = new gab("stco");
        gabVar.f = new long[0];
        ds1.s(pb4.c(gab.n, gabVar, gabVar, jArr));
        gabVar.f = jArr;
        v1aVar.a(gabVar);
    }

    public void createStsc(Track track, v1a v1aVar) {
        x1a x1aVar = new x1a("stsc");
        x1aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        ds1.s(pb4.c(x1a.h, x1aVar, x1aVar, linkedList));
        x1aVar.e = linkedList;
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
                    ds1.s(pb4.b(x1a.f, x1aVar, x1aVar));
                    x1aVar.e.add(new w1a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        v1aVar.a(x1aVar);
    }

    public void createStsd(Track track, v1a v1aVar) {
        v1aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, v1a v1aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        jqb jqbVar = new jqb("stss");
        ds1.s(pb4.c(jqb.h, jqbVar, jqbVar, syncSamples));
        jqbVar.e = syncSamples;
        v1aVar.a(jqbVar);
    }

    public void createStsz(Track track, v1a v1aVar) {
        t1a t1aVar = new t1a("stsz");
        t1aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        ds1.s(pb4.c(t1a.s, t1aVar, t1aVar, jArr));
        t1aVar.f = jArr;
        v1aVar.a(t1aVar);
    }

    public void createStts(Track track, v1a v1aVar) {
        ArrayList arrayList = new ArrayList();
        t1c t1cVar = null;
        for (long j : track.getSampleDurations()) {
            if (t1cVar == null || t1cVar.b != j) {
                t1cVar = new t1c(1L, j);
                arrayList.add(t1cVar);
            } else {
                t1cVar.a++;
            }
        }
        u1c u1cVar = new u1c("stts");
        u1cVar.e = Collections.EMPTY_LIST;
        ds1.s(pb4.c(u1c.f, u1cVar, u1cVar, arrayList));
        u1cVar.e = arrayList;
        v1aVar.a(u1cVar);
    }

    public pbc createTrackBox(Track track, Mp4Movie mp4Movie) {
        pbc pbcVar = new pbc("trak");
        ubc ubcVar = new ubc("tkhd");
        es6 es6Var = es6.j;
        ubcVar.x = es6Var;
        wha c = pb4.c(ubc.a0, ubcVar, ubcVar, new Boolean(true));
        yk9.a().getClass();
        yk9.b(c);
        ubcVar.g(ubcVar.d() | 1);
        wha c2 = pb4.c(ubc.b0, ubcVar, ubcVar, new Boolean(true));
        yk9.a().getClass();
        yk9.b(c2);
        ubcVar.g(ubcVar.d() | 2);
        wha c3 = pb4.c(ubc.c0, ubcVar, ubcVar, new Boolean(true));
        yk9.a().getClass();
        yk9.b(c3);
        ubcVar.g(ubcVar.d() | 4);
        if (track.isAudio()) {
            ds1.s(pb4.c(ubc.X, ubcVar, ubcVar, es6Var));
            ubcVar.x = es6Var;
        } else {
            es6 matrix = mp4Movie.getMatrix();
            ds1.s(pb4.c(ubc.X, ubcVar, ubcVar, matrix));
            ubcVar.x = matrix;
        }
        ds1.s(pb4.c(ubc.V, ubcVar, ubcVar, new Integer(0)));
        ubcVar.s = 0;
        Date creationTime = track.getCreationTime();
        ds1.s(pb4.c(ubc.Q, ubcVar, ubcVar, creationTime));
        ubcVar.e = creationTime;
        if (pse.a(creationTime) >= 4294967296L) {
            ubcVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        ds1.s(pb4.c(ubc.T, ubcVar, ubcVar, new Long(timescale)));
        ubcVar.n = timescale;
        if (timescale >= 4294967296L) {
            ubcVar.g(1);
        }
        double height = track.getHeight();
        ds1.s(pb4.c(ubc.Z, ubcVar, ubcVar, new Double(height)));
        ubcVar.E = height;
        double width = track.getWidth();
        ds1.s(pb4.c(ubc.Y, ubcVar, ubcVar, new Double(width)));
        ubcVar.y = width;
        ds1.s(pb4.c(ubc.U, ubcVar, ubcVar, new Integer(0)));
        ubcVar.r = 0;
        Date date = new Date();
        ds1.s(pb4.c(ubc.R, ubcVar, ubcVar, date));
        ubcVar.f = date;
        if (pse.a(date) >= 4294967296L) {
            ubcVar.h();
        }
        long trackId = track.getTrackId() + 1;
        ds1.s(pb4.c(ubc.S, ubcVar, ubcVar, new Long(trackId)));
        ubcVar.h = trackId;
        float volume = track.getVolume();
        ds1.s(pb4.c(ubc.W, ubcVar, ubcVar, new Float(volume)));
        ubcVar.w = volume;
        pbcVar.a(ubcVar);
        q93 q93Var = new q93("mdia", (byte) 2);
        pbcVar.a(q93Var);
        sy6 sy6Var = new sy6("mdhd");
        sy6Var.e = new Date();
        sy6Var.f = new Date();
        sy6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        ds1.s(pb4.c(sy6.F, sy6Var, sy6Var, creationTime2));
        sy6Var.e = creationTime2;
        long duration = track.getDuration();
        ds1.s(pb4.c(sy6.H, sy6Var, sy6Var, new Long(duration)));
        sy6Var.n = duration;
        long timeScale = track.getTimeScale();
        ds1.s(pb4.c(sy6.G, sy6Var, sy6Var, new Long(timeScale)));
        sy6Var.h = timeScale;
        ds1.s(pb4.c(sy6.I, sy6Var, sy6Var, "eng"));
        sy6Var.r = "eng";
        q93Var.a(sy6Var);
        qk5 qk5Var = new qk5("hdlr");
        qk5Var.f = null;
        qk5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        ds1.s(pb4.c(qk5.y, qk5Var, qk5Var, str));
        qk5Var.f = str;
        String handler = track.getHandler();
        ds1.s(pb4.c(qk5.E, qk5Var, qk5Var, handler));
        qk5Var.e = handler;
        q93Var.a(qk5Var);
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
        return pbcVar;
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

    /* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
            allocate.put(zz5.d("mdat"));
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

    public void createSidx(Track track, v1a v1aVar) {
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
