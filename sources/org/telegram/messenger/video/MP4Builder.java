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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, g1a g1aVar) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ht2 ht2Var = null;
        for (int i : sampleCompositions) {
            if (ht2Var == null || ht2Var.b != i) {
                ht2Var = new ht2(1, i);
                arrayList.add(ht2Var);
            } else {
                ht2Var.a++;
            }
        }
        it2 it2Var = new it2("ctts");
        it2Var.e = Collections.EMPTY_LIST;
        mq1.q(mc4.c(it2.f, it2Var, it2Var, arrayList));
        it2Var.e = arrayList;
        g1aVar.a(it2Var);
    }

    public ci4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        ci4 ci4Var = new ci4("ftyp");
        List list = Collections.EMPTY_LIST;
        ci4Var.a = "isom";
        ci4Var.b = 512L;
        ci4Var.c = linkedList;
        return ci4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        ci4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public ao7 createMovieBox(Mp4Movie mp4Movie) {
        ao7 ao7Var = new ao7("moov");
        bo7 bo7Var = new bo7("mvhd");
        bo7Var.r = 1.0d;
        bo7Var.s = 1.0f;
        is6 is6Var = is6.j;
        bo7Var.w = is6Var;
        Date date = new Date();
        mq1.q(mc4.c(bo7.U, bo7Var, bo7Var, date));
        bo7Var.e = date;
        long j = 4294967296L;
        if (mgh.a(date) >= 4294967296L) {
            bo7Var.h();
        }
        Date date2 = new Date();
        mq1.q(mc4.c(bo7.V, bo7Var, bo7Var, date2));
        bo7Var.f = date2;
        if (mgh.a(date2) >= 4294967296L) {
            bo7Var.h();
        }
        mq1.q(mc4.c(bo7.Y, bo7Var, bo7Var, is6Var));
        bo7Var.w = is6Var;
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
        mq1.q(mc4.c(bo7.X, bo7Var, bo7Var, new Long(j2)));
        bo7Var.n = j2;
        if (j2 >= j4) {
            bo7Var.h();
        }
        mq1.q(mc4.c(bo7.W, bo7Var, bo7Var, new Long(timescale)));
        bo7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        mq1.q(mc4.c(bo7.Z, bo7Var, bo7Var, new Long(size2)));
        bo7Var.x = size2;
        ao7Var.a(bo7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            ao7Var.a(createTrackBox(track3, mp4Movie));
        }
        return ao7Var;
    }

    public g01 createStbl(Track track) {
        g1a g1aVar = new g1a("stbl");
        createStsd(track, g1aVar);
        createStts(track, g1aVar);
        createCtts(track, g1aVar);
        createStss(track, g1aVar);
        createStsc(track, g1aVar);
        createStsz(track, g1aVar);
        createStco(track, g1aVar);
        return g1aVar;
    }

    public void createStco(Track track, g1a g1aVar) {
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
        s8b s8bVar = new s8b("stco");
        s8bVar.f = new long[0];
        mq1.q(mc4.c(s8b.n, s8bVar, s8bVar, jArr));
        s8bVar.f = jArr;
        g1aVar.a(s8bVar);
    }

    public void createStsc(Track track, g1a g1aVar) {
        i1a i1aVar = new i1a("stsc");
        i1aVar.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        mq1.q(mc4.c(i1a.h, i1aVar, i1aVar, linkedList));
        i1aVar.e = linkedList;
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
                    mq1.q(mc4.b(i1a.f, i1aVar, i1aVar));
                    i1aVar.e.add(new h1a(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        g1aVar.a(i1aVar);
    }

    public void createStsd(Track track, g1a g1aVar) {
        g1aVar.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, g1a g1aVar) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        uob uobVar = new uob("stss");
        mq1.q(mc4.c(uob.h, uobVar, uobVar, syncSamples));
        uobVar.e = syncSamples;
        g1aVar.a(uobVar);
    }

    public void createStsz(Track track, g1a g1aVar) {
        e1a e1aVar = new e1a("stsz");
        e1aVar.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        mq1.q(mc4.c(e1a.s, e1aVar, e1aVar, jArr));
        e1aVar.f = jArr;
        g1aVar.a(e1aVar);
    }

    public void createStts(Track track, g1a g1aVar) {
        ArrayList arrayList = new ArrayList();
        ume umeVar = null;
        for (long j : track.getSampleDurations()) {
            if (umeVar == null || umeVar.b != j) {
                umeVar = new ume(1L, j);
                arrayList.add(umeVar);
            } else {
                umeVar.a++;
            }
        }
        vme vmeVar = new vme("stts");
        vmeVar.e = Collections.EMPTY_LIST;
        mq1.q(mc4.c(vme.f, vmeVar, vmeVar, arrayList));
        vmeVar.e = arrayList;
        g1aVar.a(vmeVar);
    }

    public twe createTrackBox(Track track, Mp4Movie mp4Movie) {
        twe tweVar = new twe("trak");
        ywe yweVar = new ywe("tkhd");
        is6 is6Var = is6.j;
        yweVar.x = is6Var;
        fha c = mc4.c(ywe.d0, yweVar, yweVar, new Boolean(true));
        hk9.a().getClass();
        hk9.b(c);
        yweVar.g(yweVar.d() | 1);
        fha c2 = mc4.c(ywe.e0, yweVar, yweVar, new Boolean(true));
        hk9.a().getClass();
        hk9.b(c2);
        yweVar.g(yweVar.d() | 2);
        fha c3 = mc4.c(ywe.f0, yweVar, yweVar, new Boolean(true));
        hk9.a().getClass();
        hk9.b(c3);
        yweVar.g(yweVar.d() | 4);
        if (track.isAudio()) {
            mq1.q(mc4.c(ywe.a0, yweVar, yweVar, is6Var));
            yweVar.x = is6Var;
        } else {
            is6 matrix = mp4Movie.getMatrix();
            mq1.q(mc4.c(ywe.a0, yweVar, yweVar, matrix));
            yweVar.x = matrix;
        }
        mq1.q(mc4.c(ywe.Y, yweVar, yweVar, new Integer(0)));
        yweVar.s = 0;
        Date creationTime = track.getCreationTime();
        mq1.q(mc4.c(ywe.T, yweVar, yweVar, creationTime));
        yweVar.e = creationTime;
        if (mgh.a(creationTime) >= 4294967296L) {
            yweVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        mq1.q(mc4.c(ywe.W, yweVar, yweVar, new Long(timescale)));
        yweVar.n = timescale;
        if (timescale >= 4294967296L) {
            yweVar.g(1);
        }
        double height = track.getHeight();
        mq1.q(mc4.c(ywe.c0, yweVar, yweVar, new Double(height)));
        yweVar.H = height;
        double width = track.getWidth();
        mq1.q(mc4.c(ywe.b0, yweVar, yweVar, new Double(width)));
        yweVar.y = width;
        mq1.q(mc4.c(ywe.X, yweVar, yweVar, new Integer(0)));
        yweVar.r = 0;
        Date date = new Date();
        mq1.q(mc4.c(ywe.U, yweVar, yweVar, date));
        yweVar.f = date;
        if (mgh.a(date) >= 4294967296L) {
            yweVar.h();
        }
        long trackId = track.getTrackId() + 1;
        mq1.q(mc4.c(ywe.V, yweVar, yweVar, new Long(trackId)));
        yweVar.h = trackId;
        float volume = track.getVolume();
        mq1.q(mc4.c(ywe.Z, yweVar, yweVar, new Float(volume)));
        yweVar.w = volume;
        tweVar.a(yweVar);
        v83 v83Var = new v83("mdia", (byte) 2);
        tweVar.a(v83Var);
        yy6 yy6Var = new yy6("mdhd");
        yy6Var.e = new Date();
        yy6Var.f = new Date();
        yy6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        mq1.q(mc4.c(yy6.I, yy6Var, yy6Var, creationTime2));
        yy6Var.e = creationTime2;
        long duration = track.getDuration();
        mq1.q(mc4.c(yy6.K, yy6Var, yy6Var, new Long(duration)));
        yy6Var.n = duration;
        long timeScale = track.getTimeScale();
        mq1.q(mc4.c(yy6.J, yy6Var, yy6Var, new Long(timeScale)));
        yy6Var.h = timeScale;
        mq1.q(mc4.c(yy6.L, yy6Var, yy6Var, "eng"));
        yy6Var.r = "eng";
        v83Var.a(yy6Var);
        xk5 xk5Var = new xk5("hdlr");
        xk5Var.f = null;
        xk5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        mq1.q(mc4.c(xk5.y, xk5Var, xk5Var, str));
        xk5Var.f = str;
        String handler = track.getHandler();
        mq1.q(mc4.c(xk5.H, xk5Var, xk5Var, handler));
        xk5Var.e = handler;
        v83Var.a(xk5Var);
        v83 v83Var2 = new v83("minf", (byte) 3);
        v83Var2.a(track.getMediaHeaderBox());
        v83 v83Var3 = new v83("dinf", (byte) 0);
        v83 v83Var4 = new v83("dref", (byte) 1);
        v83Var3.a(v83Var4);
        u83 u83Var = new u83("url ");
        u83Var.g(1);
        v83Var4.a(u83Var);
        v83Var2.a(v83Var3);
        v83Var2.a(createStbl(track));
        v83Var.a(v83Var2);
        return tweVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        long position = this.fc.position();
        nm.E(this.currentMp4Movie.getCacheFile(), file);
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
        if (z2) {
            return this.fc.position();
        }
        return 0L;
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    private static class InterleaveChunkMdat implements g01 {
        private long contentSize;
        private long dataOffset;
        private mx2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // g01
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(p06.e("mdat"));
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

        @Override // g01
        public mx2 getParent() {
            return this.parent;
        }

        @Override // g01
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // g01
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // g01
        public void setParent(mx2 mx2Var) {
            this.parent = mx2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(g93 g93Var, ByteBuffer byteBuffer, long j, o01 o01Var) {
        }
    }

    public void createSidx(Track track, g1a g1aVar) {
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
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}
