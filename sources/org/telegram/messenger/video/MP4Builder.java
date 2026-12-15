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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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

    public void createCtts(Track track, z1a z1aVar) {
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
        ds1.s(sb4.c(wt2.f, wt2Var, wt2Var, arrayList));
        wt2Var.e = arrayList;
        z1aVar.a(wt2Var);
    }

    public jh4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        jh4 jh4Var = new jh4("ftyp");
        List list = Collections.EMPTY_LIST;
        jh4Var.a = "isom";
        jh4Var.b = 512L;
        jh4Var.c = linkedList;
        return jh4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        jh4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public co7 createMovieBox(Mp4Movie mp4Movie) {
        co7 co7Var = new co7("moov");
        do7 do7Var = new do7("mvhd");
        do7Var.r = 1.0d;
        do7Var.s = 1.0f;
        hs6 hs6Var = hs6.j;
        do7Var.w = hs6Var;
        Date date = new Date();
        ds1.s(sb4.c(do7.R, do7Var, do7Var, date));
        do7Var.e = date;
        long j = 4294967296L;
        if (bte.a(date) >= 4294967296L) {
            do7Var.h();
        }
        Date date2 = new Date();
        ds1.s(sb4.c(do7.S, do7Var, do7Var, date2));
        do7Var.f = date2;
        if (bte.a(date2) >= 4294967296L) {
            do7Var.h();
        }
        ds1.s(sb4.c(do7.V, do7Var, do7Var, hs6Var));
        do7Var.w = hs6Var;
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
        ds1.s(sb4.c(do7.U, do7Var, do7Var, new Long(j2)));
        do7Var.n = j2;
        if (j2 >= j4) {
            do7Var.h();
        }
        ds1.s(sb4.c(do7.T, do7Var, do7Var, new Long(timescale)));
        do7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        ds1.s(sb4.c(do7.W, do7Var, do7Var, new Long(size2)));
        do7Var.x = size2;
        co7Var.a(do7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            co7Var.a(createTrackBox(track3, mp4Movie));
        }
        return co7Var;
    }

    public zz0 createStbl(Track track) {
        z1a z1aVar = new z1a("stbl");
        createStsd(track, z1aVar);
        createStts(track, z1aVar);
        createCtts(track, z1aVar);
        createStss(track, z1aVar);
        createStsc(track, z1aVar);
        createStsz(track, z1aVar);
        createStco(track, z1aVar);
        return z1aVar;
    }

    public void createStco(Track track, z1a z1aVar) {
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
        kab kabVar = new kab("stco");
        kabVar.f = new long[0];
        ds1.s(sb4.c(kab.n, kabVar, kabVar, jArr));
        kabVar.f = jArr;
        z1aVar.a(kabVar);
    }

    public void createStsc(Track track, z1a z1aVar) {
        b2a b2aVar = new b2a("stsc");
        b2aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        ds1.s(sb4.c(b2a.h, b2aVar, b2aVar, linkedList));
        b2aVar.e = linkedList;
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
                    ds1.s(sb4.b(b2a.f, b2aVar, b2aVar));
                    b2aVar.e.add(new a2a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        z1aVar.a(b2aVar);
    }

    public void createStsd(Track track, z1a z1aVar) {
        z1aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, z1a z1aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        uqb uqbVar = new uqb("stss");
        ds1.s(sb4.c(uqb.h, uqbVar, uqbVar, syncSamples));
        uqbVar.e = syncSamples;
        z1aVar.a(uqbVar);
    }

    public void createStsz(Track track, z1a z1aVar) {
        x1a x1aVar = new x1a("stsz");
        x1aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        ds1.s(sb4.c(x1a.s, x1aVar, x1aVar, jArr));
        x1aVar.f = jArr;
        z1aVar.a(x1aVar);
    }

    public void createStts(Track track, z1a z1aVar) {
        ArrayList arrayList = new ArrayList();
        c2c c2cVar = null;
        for (long j : track.getSampleDurations()) {
            if (c2cVar == null || c2cVar.b != j) {
                c2cVar = new c2c(1L, j);
                arrayList.add(c2cVar);
            } else {
                c2cVar.a++;
            }
        }
        d2c d2cVar = new d2c("stts");
        d2cVar.e = Collections.EMPTY_LIST;
        ds1.s(sb4.c(d2c.f, d2cVar, d2cVar, arrayList));
        d2cVar.e = arrayList;
        z1aVar.a(d2cVar);
    }

    public ybc createTrackBox(Track track, Mp4Movie mp4Movie) {
        ybc ybcVar = new ybc("trak");
        dcc dccVar = new dcc("tkhd");
        hs6 hs6Var = hs6.j;
        dccVar.x = hs6Var;
        aia c = sb4.c(dcc.a0, dccVar, dccVar, new Boolean(true));
        cl9.a().getClass();
        cl9.b(c);
        dccVar.g(dccVar.d() | 1);
        aia c2 = sb4.c(dcc.b0, dccVar, dccVar, new Boolean(true));
        cl9.a().getClass();
        cl9.b(c2);
        dccVar.g(dccVar.d() | 2);
        aia c3 = sb4.c(dcc.c0, dccVar, dccVar, new Boolean(true));
        cl9.a().getClass();
        cl9.b(c3);
        dccVar.g(dccVar.d() | 4);
        if (track.isAudio()) {
            ds1.s(sb4.c(dcc.X, dccVar, dccVar, hs6Var));
            dccVar.x = hs6Var;
        } else {
            hs6 matrix = mp4Movie.getMatrix();
            ds1.s(sb4.c(dcc.X, dccVar, dccVar, matrix));
            dccVar.x = matrix;
        }
        ds1.s(sb4.c(dcc.V, dccVar, dccVar, new Integer(0)));
        dccVar.s = 0;
        Date creationTime = track.getCreationTime();
        ds1.s(sb4.c(dcc.Q, dccVar, dccVar, creationTime));
        dccVar.e = creationTime;
        if (bte.a(creationTime) >= 4294967296L) {
            dccVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        ds1.s(sb4.c(dcc.T, dccVar, dccVar, new Long(timescale)));
        dccVar.n = timescale;
        if (timescale >= 4294967296L) {
            dccVar.g(1);
        }
        double height = track.getHeight();
        ds1.s(sb4.c(dcc.Z, dccVar, dccVar, new Double(height)));
        dccVar.E = height;
        double width = track.getWidth();
        ds1.s(sb4.c(dcc.Y, dccVar, dccVar, new Double(width)));
        dccVar.y = width;
        ds1.s(sb4.c(dcc.U, dccVar, dccVar, new Integer(0)));
        dccVar.r = 0;
        Date date = new Date();
        ds1.s(sb4.c(dcc.R, dccVar, dccVar, date));
        dccVar.f = date;
        if (bte.a(date) >= 4294967296L) {
            dccVar.h();
        }
        long trackId = track.getTrackId() + 1;
        ds1.s(sb4.c(dcc.S, dccVar, dccVar, new Long(trackId)));
        dccVar.h = trackId;
        float volume = track.getVolume();
        ds1.s(sb4.c(dcc.W, dccVar, dccVar, new Float(volume)));
        dccVar.w = volume;
        ybcVar.a(dccVar);
        q93 q93Var = new q93("mdia", (byte) 2);
        ybcVar.a(q93Var);
        wy6 wy6Var = new wy6("mdhd");
        wy6Var.e = new Date();
        wy6Var.f = new Date();
        wy6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        ds1.s(sb4.c(wy6.F, wy6Var, wy6Var, creationTime2));
        wy6Var.e = creationTime2;
        long duration = track.getDuration();
        ds1.s(sb4.c(wy6.H, wy6Var, wy6Var, new Long(duration)));
        wy6Var.n = duration;
        long timeScale = track.getTimeScale();
        ds1.s(sb4.c(wy6.G, wy6Var, wy6Var, new Long(timeScale)));
        wy6Var.h = timeScale;
        ds1.s(sb4.c(wy6.I, wy6Var, wy6Var, "eng"));
        wy6Var.r = "eng";
        q93Var.a(wy6Var);
        tk5 tk5Var = new tk5("hdlr");
        tk5Var.f = null;
        tk5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        ds1.s(sb4.c(tk5.y, tk5Var, tk5Var, str));
        tk5Var.f = str;
        String handler = track.getHandler();
        ds1.s(sb4.c(tk5.E, tk5Var, tk5Var, handler));
        tk5Var.e = handler;
        q93Var.a(tk5Var);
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
        return ybcVar;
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

    /* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
            allocate.put(c06.d("mdat"));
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

    public void createSidx(Track track, z1a z1aVar) {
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
