package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class Track {
    private static Map<Integer, Integer> samplingFrequencyIndexMap;
    private String handler;
    private o3 headerBox;
    private int height;
    private boolean isAudio;
    private int[] sampleCompositions;
    private ox9 sampleDescriptionBox;
    private long[] sampleDurations;
    private LinkedList<Integer> syncSamples;
    private int timeScale;
    private long trackId;
    private float volume;
    private int width;
    private ArrayList<Sample> samples = new ArrayList<>();
    private long duration = 0;
    private Date creationTime = new Date();
    private ArrayList<SamplePresentationTime> samplePresentationTimes = new ArrayList<>();
    private boolean first = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
    static class SamplePresentationTime {
        private long dt;
        private int index;
        private long presentationTime;

        public SamplePresentationTime(int i, long j) {
            this.index = i;
            this.presentationTime = j;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        samplingFrequencyIndexMap = hashMap;
        hashMap.put(96000, 0);
        samplingFrequencyIndexMap.put(88200, 1);
        samplingFrequencyIndexMap.put(64000, 2);
        samplingFrequencyIndexMap.put(48000, 3);
        samplingFrequencyIndexMap.put(44100, 4);
        samplingFrequencyIndexMap.put(32000, 5);
        samplingFrequencyIndexMap.put(24000, 6);
        samplingFrequencyIndexMap.put(22050, 7);
        samplingFrequencyIndexMap.put(Integer.valueOf(cd1.AUDIO_CONTENT_SAMPLING_RATE), 8);
        samplingFrequencyIndexMap.put(12000, 9);
        samplingFrequencyIndexMap.put(11025, 10);
        samplingFrequencyIndexMap.put(8000, 11);
    }

    public Track(int i, MediaFormat mediaFormat, boolean z) {
        int i2;
        int i3;
        this.syncSamples = null;
        this.volume = 0.0f;
        this.trackId = i;
        this.isAudio = z;
        int i4 = 0;
        if (z) {
            this.volume = 1.0f;
            this.timeScale = mediaFormat.getInteger("sample-rate");
            this.handler = "soun";
            this.headerBox = new gta("smhd");
            this.sampleDescriptionBox = new ox9();
            a40 a40Var = new a40("mp4a");
            a40Var.f = mediaFormat.getInteger("channel-count");
            a40Var.n = mediaFormat.getInteger("sample-rate");
            a40Var.h = (byte) 16;
            ku3 ku3Var = new ku3("esds");
            ju3 ju3Var = new ju3();
            ju3Var.i = 0;
            ju3Var.o = new ArrayList();
            ju3Var.d = 0;
            sw9 sw9Var = new sw9();
            sw9Var.d = 2;
            ju3Var.n = sw9Var;
            String string = mediaFormat.containsKey("mime") ? mediaFormat.getString("mime") : "audio/mp4-latm";
            ua3 ua3Var = new ua3();
            ua3Var.k = new ArrayList();
            if ("audio/mpeg".equals(string)) {
                ua3Var.d = nr7.p1;
            } else {
                ua3Var.d = 64;
            }
            ua3Var.e = 5;
            ua3Var.g = 1536;
            if (mediaFormat.containsKey("max-bitrate")) {
                i2 = 31;
                ua3Var.h = mediaFormat.getInteger("max-bitrate");
            } else {
                i2 = 31;
                ua3Var.h = 96000L;
            }
            ua3Var.i = this.timeScale;
            i40 i40Var = new i40();
            i40Var.e = 2;
            i40Var.f = samplingFrequencyIndexMap.get(Integer.valueOf((int) a40Var.n)).intValue();
            i40Var.h = a40Var.f;
            ua3Var.j = i40Var;
            ju3Var.m = ua3Var;
            ByteBuffer allocate = ByteBuffer.allocate(ju3Var.c());
            yve.f(3, allocate);
            allocate.put((byte) ((ju3Var.c() - 2) & nr7.d4));
            yve.d(ju3Var.d, allocate);
            allocate.put((byte) (((ju3Var.e << 7) | (ju3Var.f << 6) | (ju3Var.g << 5) | (ju3Var.h & i2)) & nr7.d4));
            if (ju3Var.e > 0) {
                yve.d(ju3Var.k, allocate);
            }
            if (ju3Var.f > 0) {
                allocate.put((byte) (ju3Var.i & nr7.d4));
                allocate.put(e8f.a(ju3Var.j));
                allocate.put((byte) 0);
            }
            if (ju3Var.g > 0) {
                yve.d(ju3Var.l, allocate);
            }
            ua3 ua3Var2 = ju3Var.m;
            i40 i40Var2 = ua3Var2.j;
            if (i40Var2 == null) {
                i3 = 0;
            } else {
                if (i40Var2.e != 2) {
                    kic.f("can't serialize that yet");
                    throw null;
                }
                i3 = 4;
            }
            ByteBuffer allocate2 = ByteBuffer.allocate(i3 + 15);
            yve.f(4, allocate2);
            i40 i40Var3 = ua3Var2.j;
            if (i40Var3 != null) {
                if (i40Var3.e != 2) {
                    kic.f("can't serialize that yet");
                    throw null;
                }
                i4 = 4;
            }
            allocate2.put((byte) ((i4 + 13) & nr7.d4));
            allocate2.put((byte) (ua3Var2.d & nr7.d4));
            allocate2.put((byte) (((ua3Var2.e << 2) | (ua3Var2.f << 1) | 1) & nr7.d4));
            yve.e(ua3Var2.g, allocate2);
            allocate2.putInt((int) ua3Var2.h);
            allocate2.putInt((int) ua3Var2.i);
            i40 i40Var4 = ua3Var2.j;
            if (i40Var4 != null) {
                if (i40Var4.e != 2) {
                    kic.f("can't serialize that yet");
                    throw null;
                }
                ByteBuffer allocate3 = ByteBuffer.allocate(4);
                yve.f(5, allocate3);
                if (i40Var4.e != 2) {
                    kic.f("can't serialize that yet");
                    throw null;
                }
                allocate3.put((byte) 2);
                pv7 pv7Var = new pv7(allocate3, (byte) 2);
                pv7Var.c(i40Var4.e, 5);
                pv7Var.c(i40Var4.f, 4);
                if (i40Var4.f == 15) {
                    kic.f("can't serialize that yet");
                    throw null;
                }
                pv7Var.c(i40Var4.h, 4);
                allocate2.put(allocate3.array());
            }
            sw9 sw9Var2 = ju3Var.n;
            sw9Var2.getClass();
            ByteBuffer allocate4 = ByteBuffer.allocate(3);
            yve.f(6, allocate4);
            allocate4.put((byte) 1);
            allocate4.put((byte) (sw9Var2.d & nr7.d4));
            allocate.put(allocate2.array());
            allocate.put(allocate4.array());
            pp1.r(ba4.c(f2.h, ku3Var, ku3Var, allocate));
            ku3Var.e = allocate;
            a40Var.a(ku3Var);
            this.sampleDescriptionBox.a(a40Var);
            return;
        }
        this.width = mediaFormat.getInteger("width");
        this.height = mediaFormat.getInteger("height");
        this.timeScale = 90000;
        this.syncSamples = new LinkedList<>();
        this.handler = "vide";
        hkc hkcVar = new hkc("vmhd");
        hkcVar.e = 0;
        hkcVar.f = new int[3];
        hkcVar.g(1);
        this.headerBox = hkcVar;
        this.sampleDescriptionBox = new ox9();
        String string2 = mediaFormat.getString("mime");
        if (!string2.equals("video/avc")) {
            if (string2.equals("video/mp4v")) {
                loc locVar = new loc("mp4v");
                locVar.f = this.width;
                locVar.h = this.height;
                this.sampleDescriptionBox.a(locVar);
                return;
            }
            if (!string2.equals("video/hevc") || mediaFormat.getByteBuffer("csd-0") == null) {
                return;
            }
            byte[] array = mediaFormat.getByteBuffer("csd-0").array();
            int i5 = 0;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            for (int i9 = 0; i9 < array.length; i9++) {
                if (i5 == 3 && array[i9] == 1) {
                    if (i7 == -1) {
                        i7 = i9 - 3;
                    } else if (i8 == -1) {
                        i8 = i9 - 3;
                    } else if (i6 == -1) {
                        i6 = i9 - 3;
                    }
                }
                i5 = array[i9] == 0 ? i5 + 1 : 0;
            }
            byte[] bArr = new byte[i8 - 4];
            byte[] bArr2 = new byte[(i6 - i8) - 4];
            byte[] bArr3 = new byte[(array.length - i6) - 4];
            for (int i10 = 0; i10 < array.length; i10++) {
                if (i10 < i8) {
                    int i11 = i10 - 4;
                    if (i11 >= 0) {
                        bArr[i11] = array[i10];
                    }
                } else if (i10 < i6) {
                    int i12 = (i10 - i8) - 4;
                    if (i12 >= 0) {
                        bArr2[i12] = array[i10];
                    }
                } else {
                    int i13 = (i10 - i6) - 4;
                    if (i13 >= 0) {
                        bArr3[i13] = array[i10];
                    }
                }
            }
            try {
                loc parseFromCsd = HevcDecoderConfigurationRecord.parseFromCsd(Arrays.asList(ByteBuffer.wrap(bArr), ByteBuffer.wrap(bArr3), ByteBuffer.wrap(bArr2)));
                parseFromCsd.f = this.width;
                parseFromCsd.h = this.height;
                this.sampleDescriptionBox.a(parseFromCsd);
                return;
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        loc locVar2 = new loc("avc1");
        locVar2.f = this.width;
        locVar2.h = this.height;
        xc0 xc0Var = new xc0("avcC");
        yc0 yc0Var = new yc0();
        yc0Var.f = new ArrayList();
        yc0Var.g = new ArrayList();
        yc0Var.h = true;
        yc0Var.i = 1;
        yc0Var.j = 0;
        yc0Var.k = 0;
        yc0Var.l = new ArrayList();
        yc0Var.m = 63;
        yc0Var.n = 7;
        yc0Var.o = 31;
        yc0Var.p = 31;
        yc0Var.q = 31;
        xc0Var.a = yc0Var;
        if (mediaFormat.getByteBuffer("csd-0") != null) {
            ArrayList arrayList = new ArrayList();
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-0");
            byteBuffer.position(4);
            byte[] bArr4 = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr4);
            arrayList.add(bArr4);
            ArrayList arrayList2 = new ArrayList();
            ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("csd-1");
            byteBuffer2.position(4);
            byte[] bArr5 = new byte[byteBuffer2.remaining()];
            byteBuffer2.get(bArr5);
            arrayList2.add(bArr5);
            pp1.r(ba4.c(xc0.h, xc0Var, xc0Var, arrayList));
            xc0Var.a.f = arrayList;
            pp1.r(ba4.c(xc0.n, xc0Var, xc0Var, arrayList2));
            xc0Var.a.g = arrayList2;
        }
        if (mediaFormat.containsKey("level")) {
            int integer = mediaFormat.getInteger("level");
            if (integer == 1) {
                xc0Var.d(1);
            } else if (integer == 32) {
                xc0Var.d(2);
            } else if (integer == 4) {
                xc0Var.d(11);
            } else if (integer == 8) {
                xc0Var.d(12);
            } else if (integer == 16) {
                xc0Var.d(13);
            } else if (integer == 64) {
                xc0Var.d(21);
            } else if (integer == 128) {
                xc0Var.d(22);
            } else if (integer == 256) {
                xc0Var.d(3);
            } else if (integer == 512) {
                xc0Var.d(31);
            } else if (integer == 1024) {
                xc0Var.d(32);
            } else if (integer == 2048) {
                xc0Var.d(4);
            } else if (integer == 4096) {
                xc0Var.d(41);
            } else if (integer == 8192) {
                xc0Var.d(42);
            } else if (integer == 16384) {
                xc0Var.d(5);
            } else if (integer == 32768) {
                xc0Var.d(51);
            } else if (integer == 65536) {
                xc0Var.d(52);
            } else if (integer == 2) {
                xc0Var.d(27);
            }
        } else {
            xc0Var.d(13);
        }
        if (mediaFormat.containsKey("profile")) {
            int integer2 = mediaFormat.getInteger("profile");
            if (integer2 == 1) {
                xc0Var.e(66);
            } else if (integer2 == 2) {
                xc0Var.e(77);
            } else if (integer2 == 4) {
                xc0Var.e(88);
            } else if (integer2 == 8) {
                xc0Var.e(100);
            } else if (integer2 == 16) {
                xc0Var.e(nr7.u1);
            } else if (integer2 == 32) {
                xc0Var.e(nr7.F1);
            } else if (integer2 == 64) {
                xc0Var.e(nr7.S3);
            }
        } else {
            xc0Var.e(100);
        }
        pp1.r(ba4.c(xc0.s, xc0Var, xc0Var, new Integer(-1)));
        xc0Var.a.j = -1;
        pp1.r(ba4.c(xc0.w, xc0Var, xc0Var, new Integer(-1)));
        xc0Var.a.k = -1;
        pp1.r(ba4.c(xc0.r, xc0Var, xc0Var, new Integer(-1)));
        xc0Var.a.i = -1;
        pp1.r(ba4.c(xc0.b, xc0Var, xc0Var, new Integer(1)));
        xc0Var.a.a = 1;
        pp1.r(ba4.c(xc0.f, xc0Var, xc0Var, new Integer(3)));
        xc0Var.a.e = 3;
        pp1.r(ba4.c(xc0.d, xc0Var, xc0Var, new Integer(0)));
        xc0Var.a.c = 0;
        locVar2.a(xc0Var);
        this.sampleDescriptionBox.a(locVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$prepare$0(SamplePresentationTime samplePresentationTime, SamplePresentationTime samplePresentationTime2) {
        if (samplePresentationTime.presentationTime > samplePresentationTime2.presentationTime) {
            return 1;
        }
        return samplePresentationTime.presentationTime < samplePresentationTime2.presentationTime ? -1 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
    
        if ((r8.flags & 1) == 0) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addSample(long j, MediaCodec.BufferInfo bufferInfo) {
        boolean z = this.isAudio ? false : true;
        this.samples.add(new Sample(j, bufferInfo.size));
        LinkedList<Integer> linkedList = this.syncSamples;
        if (linkedList != null && z) {
            linkedList.add(Integer.valueOf(this.samples.size()));
        }
        ArrayList<SamplePresentationTime> arrayList = this.samplePresentationTimes;
        arrayList.add(new SamplePresentationTime(arrayList.size(), ((bufferInfo.presentationTimeUs * this.timeScale) + 500000) / 1000000));
    }

    public Date getCreationTime() {
        return this.creationTime;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getHandler() {
        return this.handler;
    }

    public int getHeight() {
        return this.height;
    }

    public long getLastFrameTimestamp() {
        return (((this.duration - this.sampleDurations[r2.length - 1]) * 1000000) - 500000) / this.timeScale;
    }

    public o3 getMediaHeaderBox() {
        return this.headerBox;
    }

    public int[] getSampleCompositions() {
        return this.sampleCompositions;
    }

    public ox9 getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public long[] getSampleDurations() {
        return this.sampleDurations;
    }

    public ArrayList<Sample> getSamples() {
        return this.samples;
    }

    public long[] getSyncSamples() {
        LinkedList<Integer> linkedList = this.syncSamples;
        if (linkedList == null || linkedList.isEmpty()) {
            return null;
        }
        long[] jArr = new long[this.syncSamples.size()];
        for (int i = 0; i < this.syncSamples.size(); i++) {
            jArr[i] = this.syncSamples.get(i).intValue();
        }
        return jArr;
    }

    public int getTimeScale() {
        return this.timeScale;
    }

    public long getTrackId() {
        return this.trackId;
    }

    public float getVolume() {
        return this.volume;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isAudio() {
        return this.isAudio;
    }

    public void prepare() {
        int i;
        long j;
        long j2 = 0;
        this.duration = 0L;
        ArrayList arrayList = new ArrayList(this.samplePresentationTimes);
        Collections.sort(this.samplePresentationTimes, new a(false ? 1 : 0));
        this.sampleDurations = new long[this.samplePresentationTimes.size()];
        long j3 = Long.MAX_VALUE;
        long j4 = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            if (i2 >= this.samplePresentationTimes.size()) {
                break;
            }
            SamplePresentationTime samplePresentationTime = this.samplePresentationTimes.get(i2);
            long j5 = samplePresentationTime.presentationTime - j4;
            j4 = samplePresentationTime.presentationTime;
            this.sampleDurations[samplePresentationTime.index] = j5;
            if (samplePresentationTime.index != 0) {
                j = j2;
                this.duration += j5;
            } else {
                j = j2;
            }
            if (j5 > j && j5 < 2147483647L) {
                j3 = Math.min(j3, j5);
            }
            if (samplePresentationTime.index != i2) {
                z = true;
            }
            i2++;
            j2 = j;
            z = z;
        }
        long[] jArr = this.sampleDurations;
        if (jArr.length > 0) {
            jArr[0] = j3;
            this.duration += j3;
        }
        for (i = 1; i < arrayList.size(); i++) {
            ((SamplePresentationTime) arrayList.get(i)).dt = this.sampleDurations[i] + ((SamplePresentationTime) arrayList.get(i - 1)).dt;
        }
        if (z) {
            this.sampleCompositions = new int[this.samplePresentationTimes.size()];
            for (int i3 = 0; i3 < this.samplePresentationTimes.size(); i3++) {
                SamplePresentationTime samplePresentationTime2 = this.samplePresentationTimes.get(i3);
                this.sampleCompositions[samplePresentationTime2.index] = (int) (samplePresentationTime2.presentationTime - samplePresentationTime2.dt);
            }
        }
    }
}
