// default package

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class shb {
    public static String K;
    public static lp3 L;
    public boolean A;
    public final ArrayList B;
    public nhb C;
    public rd1 D;
    public float E;
    public int F;
    public wn1 G;
    public jza H;
    public final aua I;
    public final Set a;
    public final String b;
    public final qhb c;
    public int d;
    public final Runnable e;
    public lp3 f;
    public int g;
    public boolean h;
    public final boolean i;
    public final fg j;
    public final HashMap k;
    public int l;
    public boolean m;
    public AtomicBoolean n;
    public upc o;
    public ArrayList p;
    public boolean q;
    public final TreeMap r;
    public final HashMap s;
    public long t;
    public long u;
    public long v;
    public ohb w;
    public boolean x;
    public boolean y;
    public boolean z;
    public static final long[] J = {30000, 90000};
    public static final int M = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 2));

    public shb(qhb qhbVar, d3c d3cVar, String str, fg fgVar, hlc hlcVar) {
        lp3 k0;
        jp3 jp3Var;
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.k = new HashMap();
        this.l = -1;
        int i = 1;
        this.q = true;
        this.r = new TreeMap();
        this.s = new HashMap();
        this.t = Long.MAX_VALUE;
        this.B = new ArrayList();
        this.F = 1;
        this.I = new aua((Object) this, (byte) 7);
        this.c = qhbVar;
        this.e = hlcVar;
        this.j = fgVar;
        this.w = d3cVar;
        this.i = true;
        this.d = 1;
        this.b = qhbVar.c().concat("|0");
        byte b = 0;
        if (str != null) {
            jp3[] jp3VarArr = DictationAsr.a;
            boolean[] zArr = {false};
            lp3 lp3Var = null;
            if (!TextUtils.isEmpty(str) && (k0 = DictationAsr.k0(null)) != null) {
                zArr[0] = true;
                boolean startsWith = str.startsWith("-");
                String[] split = (startsWith ? str.substring(1) : str).split(",");
                lp3 o0 = DictationAsr.o0(split[0], k0, true);
                if (o0 != null && (!startsWith || (!"other".equals(split[0]) && !"nospeech".equals(split[0])))) {
                    StringBuilder sb = new StringBuilder((String) o0.c);
                    while (true) {
                        int length = split.length;
                        jp3Var = (jp3) o0.b;
                        if (i >= length) {
                            break;
                        }
                        if (jp3Var.c(split[i])) {
                            if (!("," + ((Object) sb) + ",").contains("," + split[i] + ",")) {
                                sb.append(',');
                                sb.append(split[i]);
                            }
                        }
                        i++;
                    }
                    lp3Var = new lp3(jp3Var, sb.toString(), (List) k0.d, b);
                }
            }
            if (zArr[0]) {
                StringBuilder p = ct8.p("Dictation: captions: heard before, ", str, " → ");
                p.append(lp3Var != null ? lp3Var : "no model");
                bg4.b(p.toString());
                if (lp3Var != null) {
                    bm.f3(new fhb(this, lp3Var, b));
                    return;
                }
                return;
            }
        }
        if (this.b.equals(K)) {
            bm.f3(new fhb(this, L, b));
        } else {
            g(b(d3cVar.get()), 0);
        }
    }

    public static int b(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float[] c(qhb qhbVar, long j, long j2, long[] jArr, shb shbVar, AtomicBoolean atomicBoolean) {
        MediaExtractor mediaExtractor;
        Closeable closeable;
        long j3;
        MediaFormat mediaFormat;
        MediaCodec mediaCodec;
        int integer;
        long j4;
        int dequeueOutputBuffer;
        MediaExtractor mediaExtractor2;
        String str;
        String str2;
        long j5;
        MediaCodec mediaCodec2;
        MediaCodec mediaCodec3;
        String str3 = "channel-count";
        String str4 = "sample-rate";
        long j6 = 1000;
        long max = Math.max(0L, j) * 1000;
        long j7 = j + 600000;
        if (j2 > j) {
            j7 = Math.min(j2, j7);
        }
        long j8 = j7 * 1000;
        MediaExtractor mediaExtractor3 = new MediaExtractor();
        MediaCodec mediaCodec4 = null;
        try {
            closeable = qhbVar.f(mediaExtractor3);
            if (shbVar != null && closeable != null) {
                try {
                    shbVar.a.add(closeable);
                    if (shbVar.h) {
                        ((rhb) closeable).close();
                    }
                } catch (Throwable th) {
                    th = th;
                    mediaExtractor = mediaExtractor3;
                    if (mediaCodec4 != null) {
                    }
                    mediaExtractor.release();
                    if (closeable == null) {
                    }
                }
            }
            int i = 0;
            while (true) {
                if (i >= mediaExtractor3.getTrackCount()) {
                    j3 = j6;
                    mediaFormat = null;
                    break;
                }
                mediaFormat = mediaExtractor3.getTrackFormat(i);
                j3 = j6;
                String string = mediaFormat.getString("mime");
                if (string != null && string.startsWith("audio/")) {
                    mediaExtractor3.selectTrack(i);
                    break;
                }
                i++;
                j6 = j3;
            }
            if (mediaFormat == null) {
                mediaExtractor3.release();
                if (closeable != null) {
                    if (shbVar != null) {
                        shbVar.a.remove(closeable);
                    }
                    try {
                        ((rhb) closeable).close();
                        return null;
                    } catch (Throwable unused) {
                    }
                }
                return null;
            }
            if (max > 0) {
                mediaExtractor3.seekTo(max, 0);
            }
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
            try {
                createDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
                createDecoderByType.start();
                if (mediaFormat.containsKey("sample-rate")) {
                    try {
                        integer = mediaFormat.getInteger("sample-rate");
                    } catch (Throwable th2) {
                        th = th2;
                        mediaExtractor = mediaExtractor3;
                        mediaCodec4 = createDecoderByType;
                        if (mediaCodec4 != null) {
                        }
                        mediaExtractor.release();
                        if (closeable == null) {
                        }
                    }
                } else {
                    integer = 48000;
                }
                int integer2 = mediaFormat.containsKey("channel-count") ? mediaFormat.getInteger("channel-count") : 1;
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                float[] fArr = new float[480000];
                boolean z = false;
                int i2 = 0;
                boolean z2 = false;
                long j9 = -1;
                double d = 0.0d;
                while (!z) {
                    if (atomicBoolean != null) {
                        if (atomicBoolean.get()) {
                            try {
                                createDecoderByType.stop();
                                createDecoderByType.release();
                            } catch (Throwable unused2) {
                            }
                            mediaExtractor3.release();
                            if (closeable == null) {
                                return null;
                            }
                            if (shbVar != null) {
                                shbVar.a.remove(closeable);
                            }
                            try {
                                ((rhb) closeable).close();
                                return null;
                            } catch (Throwable unused3) {
                                return null;
                            }
                        }
                    }
                    try {
                        if (z2) {
                            j4 = j8;
                        } else {
                            j4 = j8;
                            try {
                                int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(5000L);
                                if (dequeueInputBuffer >= 0) {
                                    int readSampleData = mediaExtractor3.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                    try {
                                        if (readSampleData >= 0) {
                                            try {
                                                if (mediaExtractor3.getSampleTime() <= j4) {
                                                    mediaCodec2 = createDecoderByType;
                                                    try {
                                                        mediaCodec2.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor3.getSampleTime(), 0);
                                                        mediaExtractor3.advance();
                                                        mediaCodec = mediaCodec2;
                                                        dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 5000L);
                                                        if (dequeueOutputBuffer == -2) {
                                                            try {
                                                                MediaFormat outputFormat = mediaCodec.getOutputFormat();
                                                                if (outputFormat.containsKey(str4)) {
                                                                    integer = outputFormat.getInteger(str4);
                                                                }
                                                                if (outputFormat.containsKey(str3)) {
                                                                    integer2 = outputFormat.getInteger(str3);
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                mediaCodec4 = mediaCodec;
                                                                mediaExtractor = mediaExtractor3;
                                                                if (mediaCodec4 != null) {
                                                                }
                                                                mediaExtractor.release();
                                                                if (closeable == null) {
                                                                }
                                                            }
                                                        } else if (dequeueOutputBuffer >= 0) {
                                                            if ((bufferInfo.flags & 4) != 0) {
                                                                z = true;
                                                            }
                                                            if (bufferInfo.size > 0) {
                                                                long j10 = bufferInfo.presentationTimeUs;
                                                                if (j10 + 100000 >= max) {
                                                                    if (j9 < 0) {
                                                                        jArr[0] = j10 / j3;
                                                                        j9 = j10;
                                                                    }
                                                                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(dequeueOutputBuffer);
                                                                    outputBuffer.position(bufferInfo.offset);
                                                                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                                                    ShortBuffer asShortBuffer = outputBuffer.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer();
                                                                    int remaining = asShortBuffer.remaining() / Math.max(1, integer2);
                                                                    str = str3;
                                                                    str2 = str4;
                                                                    double d2 = integer / 16000.0d;
                                                                    double d3 = remaining;
                                                                    int i3 = i2;
                                                                    int i4 = i3 + ((int) (d3 / d2)) + 2;
                                                                    j5 = max;
                                                                    if (i4 > 9680000) {
                                                                        z = true;
                                                                    }
                                                                    if (fArr.length < i4) {
                                                                        fArr = Arrays.copyOf(fArr, Math.max(i4, fArr.length << 1));
                                                                    }
                                                                    i2 = i3;
                                                                    double d4 = d;
                                                                    while (d4 < d3) {
                                                                        int i5 = (int) d4;
                                                                        d4 += d2;
                                                                        mediaExtractor = mediaExtractor3;
                                                                        try {
                                                                            int max2 = Math.max(i5 + 1, Math.min(remaining, (int) d4));
                                                                            float[] fArr2 = fArr;
                                                                            int i6 = i5;
                                                                            int i7 = 0;
                                                                            while (i6 < max2) {
                                                                                int i8 = max2;
                                                                                int i9 = 0;
                                                                                while (i9 < integer2) {
                                                                                    int i10 = i9;
                                                                                    i7 += asShortBuffer.get((i6 * integer2) + i10);
                                                                                    i9 = i10 + 1;
                                                                                }
                                                                                i6++;
                                                                                max2 = i8;
                                                                            }
                                                                            fArr2[i2] = (i7 / ((max2 - i5) * integer2)) / 32768.0f;
                                                                            i2++;
                                                                            fArr = fArr2;
                                                                            mediaExtractor3 = mediaExtractor;
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            mediaCodec4 = mediaCodec;
                                                                            if (mediaCodec4 != null) {
                                                                                try {
                                                                                    mediaCodec4.stop();
                                                                                    mediaCodec4.release();
                                                                                } catch (Throwable unused4) {
                                                                                }
                                                                            }
                                                                            mediaExtractor.release();
                                                                            if (closeable == null) {
                                                                                throw th;
                                                                            }
                                                                            if (shbVar != null) {
                                                                                shbVar.a.remove(closeable);
                                                                            }
                                                                            try {
                                                                                ((rhb) closeable).close();
                                                                                throw th;
                                                                            } catch (Throwable unused5) {
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    }
                                                                    mediaExtractor2 = mediaExtractor3;
                                                                    fArr = fArr;
                                                                    d = d4 - d3;
                                                                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                                    str3 = str;
                                                                    str4 = str2;
                                                                    max = j5;
                                                                    mediaExtractor3 = mediaExtractor2;
                                                                    createDecoderByType = mediaCodec;
                                                                    j8 = j4;
                                                                }
                                                            }
                                                            mediaExtractor2 = mediaExtractor3;
                                                            str = str3;
                                                            str2 = str4;
                                                            j5 = max;
                                                            i2 = i2;
                                                            mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                            str3 = str;
                                                            str4 = str2;
                                                            max = j5;
                                                            mediaExtractor3 = mediaExtractor2;
                                                            createDecoderByType = mediaCodec;
                                                            j8 = j4;
                                                        }
                                                        mediaExtractor2 = mediaExtractor3;
                                                        str = str3;
                                                        str2 = str4;
                                                        j5 = max;
                                                        str3 = str;
                                                        str4 = str2;
                                                        max = j5;
                                                        mediaExtractor3 = mediaExtractor2;
                                                        createDecoderByType = mediaCodec;
                                                        j8 = j4;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        mediaExtractor = mediaExtractor3;
                                                        mediaCodec4 = mediaCodec2;
                                                        if (mediaCodec4 != null) {
                                                        }
                                                        mediaExtractor.release();
                                                        if (closeable == null) {
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                mediaCodec2 = createDecoderByType;
                                            }
                                        }
                                        mediaCodec3.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        mediaCodec = mediaCodec3;
                                        z2 = true;
                                        dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 5000L);
                                        if (dequeueOutputBuffer == -2) {
                                        }
                                        mediaExtractor2 = mediaExtractor3;
                                        str = str3;
                                        str2 = str4;
                                        j5 = max;
                                        str3 = str;
                                        str4 = str2;
                                        max = j5;
                                        mediaExtractor3 = mediaExtractor2;
                                        createDecoderByType = mediaCodec;
                                        j8 = j4;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        mediaCodec = mediaCodec3;
                                        mediaCodec4 = mediaCodec;
                                        mediaExtractor = mediaExtractor3;
                                        if (mediaCodec4 != null) {
                                        }
                                        mediaExtractor.release();
                                        if (closeable == null) {
                                        }
                                    }
                                    mediaCodec3 = createDecoderByType;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                mediaCodec = createDecoderByType;
                            }
                        }
                        dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 5000L);
                        if (dequeueOutputBuffer == -2) {
                        }
                        mediaExtractor2 = mediaExtractor3;
                        str = str3;
                        str2 = str4;
                        j5 = max;
                        str3 = str;
                        str4 = str2;
                        max = j5;
                        mediaExtractor3 = mediaExtractor2;
                        createDecoderByType = mediaCodec;
                        j8 = j4;
                    } catch (Throwable th9) {
                        th = th9;
                        mediaExtractor = mediaExtractor3;
                        mediaCodec4 = mediaCodec;
                        if (mediaCodec4 != null) {
                        }
                        mediaExtractor.release();
                        if (closeable == null) {
                        }
                    }
                    mediaCodec = createDecoderByType;
                }
                mediaExtractor = mediaExtractor3;
                mediaCodec = createDecoderByType;
                int i11 = i2;
                float[] copyOf = i11 == 0 ? null : Arrays.copyOf(fArr, i11);
                try {
                    mediaCodec.stop();
                    mediaCodec.release();
                } catch (Throwable unused6) {
                }
                mediaExtractor.release();
                if (closeable != null) {
                    if (shbVar != null) {
                        shbVar.a.remove(closeable);
                    }
                    try {
                        ((rhb) closeable).close();
                    } catch (Throwable unused7) {
                    }
                }
                return copyOf;
            } catch (Throwable th10) {
                th = th10;
                mediaExtractor = mediaExtractor3;
                mediaCodec = createDecoderByType;
            }
        } catch (Throwable th11) {
            th = th11;
            mediaExtractor = mediaExtractor3;
            closeable = null;
        }
    }

    public static long h(int[] iArr, int i) {
        return iArr[((i + 1) << 2) + 2] - iArr[(i << 2) + 3];
    }

    public static int k(int i, int i2, float[] fArr) {
        int max = Math.max(0, i);
        int min = Math.min(fArr.length, i2);
        int max2 = Math.max(0, Math.min(fArr.length, (max + min) / 2));
        double d = Double.MAX_VALUE;
        while (true) {
            int i3 = max + 1600;
            if (i3 > min) {
                return max2;
            }
            double d2 = 0.0d;
            for (int i4 = max; i4 < i3; i4++) {
                float f = fArr[i4];
                d2 += f * f;
            }
            if (d2 < d) {
                max2 = max + 800;
                d = d2;
            }
            max += 800;
        }
    }

    public static float q(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public final void a() {
        if (this.p == null || this.f == null) {
            return;
        }
        String str = "1/30000/1500/" + this.f;
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mhb mhbVar = (mhb) obj;
            if (str.equals(mhbVar.b)) {
                Integer valueOf = Integer.valueOf(mhbVar.a);
                TreeMap treeMap = this.r;
                if (!treeMap.containsKey(valueOf)) {
                    this.k.remove(Integer.valueOf(mhbVar.a));
                    jhb jhbVar = new jhb();
                    jhbVar.a = mhbVar.f;
                    jhbVar.b = mhbVar.g;
                    jhbVar.c = true;
                    treeMap.put(Integer.valueOf(mhbVar.a), jhbVar);
                    long j = mhbVar.c;
                    HashMap hashMap = this.s;
                    if (j >= 0) {
                        hashMap.put(Integer.valueOf(mhbVar.a), Long.valueOf(mhbVar.c));
                    }
                    if (mhbVar.d >= 0) {
                        hashMap.put(Integer.valueOf(mhbVar.a + 1), Long.valueOf(mhbVar.d));
                    }
                    long j2 = mhbVar.e;
                    if (j2 >= 0) {
                        this.t = Math.min(this.t, Math.max(j2, 1L));
                    }
                    if (mhbVar.f != null) {
                        this.z = true;
                    }
                    i++;
                }
            }
        }
        this.p = null;
        if (i > 0) {
            l();
        }
    }

    public final void d(int i, lhb lhbVar) {
        khb khbVar = (khb) this.k.remove(Integer.valueOf(i));
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.n = khbVar != null ? null : atomicBoolean;
        if (this.i) {
            aua auaVar = this.I;
            bm.r(auaVar);
            bm.g3(auaVar, 100L);
        }
        long j = i * 30000;
        new Thread(new ug7(this, khbVar, lhbVar, j, j + 30000, atomicBoolean, i), "StoryCaptions").start();
    }

    public final float[] e(qhb qhbVar, long j, long j2, long[] jArr, AtomicBoolean atomicBoolean) {
        int length;
        int i;
        long j3 = j2 - j;
        int max = (int) Math.max(1L, Math.min(M, j3 / 5000));
        if (max < 2) {
            return c(qhbVar, j, j2, jArr, this, atomicBoolean);
        }
        long[] jArr2 = new long[max + 1];
        for (int i2 = 0; i2 <= max; i2++) {
            jArr2[i2] = ((i2 * j3) / max) + j;
        }
        float[][] fArr = new float[max][];
        long[][] jArr3 = new long[max][];
        Thread[] threadArr = new Thread[max];
        int i3 = 1;
        for (int i4 = 1; i4 < max; i4++) {
            jArr3[i4] = new long[]{jArr2[i4]};
            Thread thread = new Thread(new pu((Object) this, (Object) fArr, i4, (Object) qhbVar, (Object) jArr2, (Object) jArr3, (Object) atomicBoolean, (byte) 19), "StoryCaptions");
            threadArr[i4] = thread;
            thread.start();
        }
        jArr3[0] = jArr;
        try {
            fArr[0] = c(qhbVar, j, jArr2[1], jArr, this, atomicBoolean);
            if (fArr[0] == null) {
                return null;
            }
            int[] iArr = new int[max];
            int[] iArr2 = new int[max];
            int i5 = 0;
            int i6 = 0;
            while (i5 < max) {
                float[] fArr2 = fArr[i5];
                if (fArr2 == null) {
                    break;
                }
                iArr[i5] = i5 == 0 ? 0 : (int) ((jArr2[i5] - jArr3[i5][0]) << 4);
                int i7 = max - 1;
                if (i5 != i7) {
                    int i8 = i5 + 1;
                    if (fArr[i8] != null) {
                        length = (int) ((jArr2[i8] - jArr3[i5][0]) << 4);
                        iArr2[i5] = length;
                        i = iArr[i5];
                        if (i >= 0 || i > fArr2.length || length < i || (length > fArr2.length && i5 < i7 && fArr[i5 + 1] != null)) {
                            return c(qhbVar, j, j2, jArr, this, atomicBoolean);
                        }
                        int min = Math.min(length, fArr2.length);
                        iArr2[i5] = min;
                        i6 += min - iArr[i5];
                        i5++;
                    }
                }
                length = fArr2.length;
                iArr2[i5] = length;
                i = iArr[i5];
                if (i >= 0) {
                }
                return c(qhbVar, j, j2, jArr, this, atomicBoolean);
            }
            float[] fArr3 = new float[i6];
            int i9 = 0;
            for (int i10 = 0; i10 < max; i10++) {
                float[] fArr4 = fArr[i10];
                if (fArr4 == null) {
                    break;
                }
                int i11 = iArr[i10];
                System.arraycopy(fArr4, i11, fArr3, i9, iArr2[i10] - i11);
                i9 += iArr2[i10] - iArr[i10];
            }
            return fArr3;
        } finally {
            while (i3 < max) {
                threadArr[i3].join();
                i3++;
            }
        }
    }

    public final void f() {
        int i;
        Closeable[] closeableArr;
        this.h = true;
        this.o = null;
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        bm.r(this.I);
        this.k.clear();
        o();
        synchronized (this.a) {
            closeableArr = (Closeable[]) this.a.toArray(new Closeable[0]);
        }
        for (Closeable closeable : closeableArr) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public final void g(int i, int i2) {
        this.l = i;
        this.m = true;
        d(i, new wv2(this, i, SystemClock.elapsedRealtime(), i2));
    }

    public final boolean i(int i) {
        jhb jhbVar = (jhb) this.r.get(Integer.valueOf(i));
        return (jhbVar != null && jhbVar.c) || ((long) i) * 30000 >= this.t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        int b;
        int b2;
        nhb nhbVar;
        if (!this.x || this.y || this.h || this.f == null || !this.q) {
            return;
        }
        int b3 = b(this.u);
        long j = this.v;
        if (j <= this.u) {
            j = this.t;
            if (j == Long.MAX_VALUE) {
                b = ConnectionsManager.DEFAULT_DATACENTER_ID;
                ohb ohbVar = this.w;
                b2 = b(ohbVar == null ? ohbVar.get() : this.u);
                if (i(b2)) {
                    int i = -1;
                    if (this.d >= 0) {
                        for (int i2 = b2 + 1; i2 <= this.d + b2 && i < 0 && i2 * 30000 < this.t; i2++) {
                            if (!i(i2)) {
                                i = i2;
                            }
                        }
                    } else {
                        for (int max = Math.max(b3, b2); max <= b && i < 0 && max * 30000 < this.t; max++) {
                            if (!i(max)) {
                                i = max;
                            }
                        }
                        while (b3 < b2 && b3 <= b && i < 0) {
                            if (!i(b3)) {
                                i = b3;
                            }
                            b3++;
                        }
                    }
                    b2 = i;
                }
                if (b2 >= 0) {
                    if (this.A || (nhbVar = this.C) == null) {
                        return;
                    }
                    this.A = true;
                    nhbVar.a(this.B);
                    return;
                }
                this.y = true;
                this.l = b2;
                this.m = false;
                if (!DictationAsr.H((jp3) this.f.b) && DictationAsr.C((jp3) this.f.b)) {
                    DictationAsr.B0((jp3) this.f.b, false, new if6());
                }
                final int i3 = this.g;
                final long j2 = b2 * 30000;
                final long j3 = 30000 + j2;
                Integer valueOf = Integer.valueOf(b2);
                HashMap hashMap = this.s;
                final Long l = (Long) hashMap.get(valueOf);
                final Long l2 = (Long) hashMap.get(Integer.valueOf(b2 + 1));
                final int i4 = b2;
                d(i4, new lhb() { // from class: hhb
                    /* JADX WARN: Removed duplicated region for block: B:17:0x00e9  */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
                    @Override // lhb
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(khb khbVar, final boolean z) {
                        long j4;
                        final long j5;
                        final long j6;
                        long j7;
                        final float[] fArr;
                        char c;
                        long j8;
                        long k;
                        long longValue;
                        float[] fArr2 = khbVar.a;
                        long j9 = khbVar.b;
                        long j10 = khbVar.c;
                        long j11 = j2;
                        long j12 = j3;
                        final int i5 = i4;
                        if (fArr2 == null || z) {
                            j4 = j9;
                            j5 = j11;
                            j6 = j5;
                            j7 = Long.MAX_VALUE;
                        } else {
                            long j13 = khbVar.d;
                            long length = (fArr2.length / 16) + j13;
                            long j14 = length < j10 - 1000 ? length : Long.MAX_VALUE;
                            if (i5 == 0) {
                                j8 = 2000;
                                k = j13;
                                c = 4;
                            } else {
                                c = 4;
                                Long l3 = l;
                                if (l3 != null) {
                                    k = l3.longValue();
                                    j8 = 2000;
                                } else {
                                    j8 = 2000;
                                    k = j13 + (shb.k(((int) ((j11 - 2000) - j13)) << 4, ((int) ((j11 + 2000) - j13)) << 4, fArr2) / 16);
                                }
                            }
                            if (j14 <= j12 + j8) {
                                longValue = j14;
                            } else {
                                Long l4 = l2;
                                longValue = l4 != null ? l4.longValue() : (shb.k(((int) ((j12 - j8) - j13)) << 4, ((int) (r5 - j13)) << 4, fArr2) / 16) + j13;
                            }
                            long max2 = Math.max(j13, Math.min(length, k));
                            j12 = Math.max(max2, Math.min(length, longValue));
                            int max3 = (int) Math.max(0L, Math.min(fArr2.length, ((max2 - 1500) - j13) << c));
                            j4 = j9;
                            int max4 = (int) Math.max(max3, Math.min(fArr2.length, ((j12 + 1500) - j13) << c));
                            long j15 = (max3 / 16) + j13;
                            if (j12 - max2 >= 100) {
                                j6 = j15;
                                j5 = max2;
                                fArr = Arrays.copyOfRange(fArr2, max3, max4);
                                j7 = j14;
                                final long j16 = fArr2 != null ? j4 : j7;
                                final shb shbVar = shb.this;
                                final int i6 = i3;
                                final long j17 = j12;
                                bm.f3(new Runnable() { // from class: ihb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        nhb nhbVar2;
                                        shb shbVar2 = shb.this;
                                        int i7 = i6;
                                        boolean z2 = z;
                                        int i8 = i5;
                                        long j18 = j16;
                                        final float[] fArr3 = fArr;
                                        long j19 = j5;
                                        long j20 = j17;
                                        long j21 = j6;
                                        HashMap hashMap2 = shbVar2.s;
                                        if (shbVar2.h || i7 != shbVar2.g) {
                                            return;
                                        }
                                        if (z2) {
                                            if (shbVar2.l == i8) {
                                                shbVar2.l = -1;
                                            }
                                            shbVar2.y = false;
                                            shbVar2.j();
                                            return;
                                        }
                                        if (j18 != Long.MAX_VALUE) {
                                            shbVar2.t = Math.min(shbVar2.t, Math.max(j18, 1L));
                                        }
                                        jhb jhbVar = new jhb();
                                        shbVar2.r.put(Integer.valueOf(i8), jhbVar);
                                        if (fArr3 == null) {
                                            jhbVar.c = true;
                                            shbVar2.y = false;
                                            if (shbVar2.l == i8) {
                                                shbVar2.l = -1;
                                            }
                                            if (i8 != 0 || shbVar2.t > 1 || shbVar2.z || (nhbVar2 = shbVar2.C) == null) {
                                                shbVar2.j();
                                                return;
                                            } else {
                                                shbVar2.x = false;
                                                nhbVar2.f();
                                                return;
                                            }
                                        }
                                        hashMap2.put(Integer.valueOf(i8), Long.valueOf(j19));
                                        if (j20 < shbVar2.t) {
                                            hashMap2.put(Integer.valueOf(i8 + 1), Long.valueOf(j20));
                                        }
                                        if (i8 == 0) {
                                            j19 = Long.MIN_VALUE;
                                        }
                                        if (j20 >= shbVar2.t) {
                                            j20 = Long.MAX_VALUE;
                                        }
                                        jp3 jp3Var = (jp3) shbVar2.f.b;
                                        if (shbVar2.C != null && shbVar2.H == null && !DictationAsr.H(jp3Var) && !DictationAsr.C(jp3Var)) {
                                            jza jzaVar = new jza(shbVar2, jp3Var, new long[2], (byte) 22);
                                            shbVar2.H = jzaVar;
                                            DictationAsr.j(jzaVar);
                                        }
                                        jza jzaVar2 = shbVar2.H;
                                        final lp3 lp3Var = shbVar2.f;
                                        final ghb ghbVar = new ghb(shbVar2, i7, jhbVar, j21, j19, j20, i8);
                                        jp3[] jp3VarArr = DictationAsr.a;
                                        final boolean[] zArr = {false};
                                        DictationAsr.B0((jp3) lp3Var.b, true, new kp3() { // from class: ep3
                                            @Override // kp3
                                            public final void a(boolean z3) {
                                                boolean[] zArr2 = zArr;
                                                ghb ghbVar2 = ghbVar;
                                                float[] fArr4 = fArr3;
                                                lp3 lp3Var2 = lp3Var;
                                                jp3[] jp3VarArr2 = DictationAsr.a;
                                                if (zArr2[0]) {
                                                    return;
                                                }
                                                if (z3) {
                                                    new Thread(new kp1(fArr4, lp3Var2, ghbVar2, zArr2, (byte) 13), "DictationAsrFile").start();
                                                } else {
                                                    ghbVar2.a(null, null, true);
                                                }
                                            }
                                        });
                                        shbVar2.G = new wn1(zArr, (byte) 2);
                                        if (jzaVar2 == null || jzaVar2 != shbVar2.H) {
                                            return;
                                        }
                                        jzaVar2.run();
                                    }
                                });
                            }
                            j6 = j15;
                            j5 = max2;
                            j7 = j14;
                        }
                        fArr = null;
                        if (fArr2 != null) {
                        }
                        final shb shbVar2 = shb.this;
                        final int i62 = i3;
                        final long j172 = j12;
                        bm.f3(new Runnable() { // from class: ihb
                            @Override // java.lang.Runnable
                            public final void run() {
                                nhb nhbVar2;
                                shb shbVar22 = shb.this;
                                int i7 = i62;
                                boolean z2 = z;
                                int i8 = i5;
                                long j18 = j16;
                                final float[] fArr3 = fArr;
                                long j19 = j5;
                                long j20 = j172;
                                long j21 = j6;
                                HashMap hashMap2 = shbVar22.s;
                                if (shbVar22.h || i7 != shbVar22.g) {
                                    return;
                                }
                                if (z2) {
                                    if (shbVar22.l == i8) {
                                        shbVar22.l = -1;
                                    }
                                    shbVar22.y = false;
                                    shbVar22.j();
                                    return;
                                }
                                if (j18 != Long.MAX_VALUE) {
                                    shbVar22.t = Math.min(shbVar22.t, Math.max(j18, 1L));
                                }
                                jhb jhbVar = new jhb();
                                shbVar22.r.put(Integer.valueOf(i8), jhbVar);
                                if (fArr3 == null) {
                                    jhbVar.c = true;
                                    shbVar22.y = false;
                                    if (shbVar22.l == i8) {
                                        shbVar22.l = -1;
                                    }
                                    if (i8 != 0 || shbVar22.t > 1 || shbVar22.z || (nhbVar2 = shbVar22.C) == null) {
                                        shbVar22.j();
                                        return;
                                    } else {
                                        shbVar22.x = false;
                                        nhbVar2.f();
                                        return;
                                    }
                                }
                                hashMap2.put(Integer.valueOf(i8), Long.valueOf(j19));
                                if (j20 < shbVar22.t) {
                                    hashMap2.put(Integer.valueOf(i8 + 1), Long.valueOf(j20));
                                }
                                if (i8 == 0) {
                                    j19 = Long.MIN_VALUE;
                                }
                                if (j20 >= shbVar22.t) {
                                    j20 = Long.MAX_VALUE;
                                }
                                jp3 jp3Var = (jp3) shbVar22.f.b;
                                if (shbVar22.C != null && shbVar22.H == null && !DictationAsr.H(jp3Var) && !DictationAsr.C(jp3Var)) {
                                    jza jzaVar = new jza(shbVar22, jp3Var, new long[2], (byte) 22);
                                    shbVar22.H = jzaVar;
                                    DictationAsr.j(jzaVar);
                                }
                                jza jzaVar2 = shbVar22.H;
                                final lp3 lp3Var = shbVar22.f;
                                final ghb ghbVar = new ghb(shbVar22, i7, jhbVar, j21, j19, j20, i8);
                                jp3[] jp3VarArr = DictationAsr.a;
                                final boolean[] zArr = {false};
                                DictationAsr.B0((jp3) lp3Var.b, true, new kp3() { // from class: ep3
                                    @Override // kp3
                                    public final void a(boolean z3) {
                                        boolean[] zArr2 = zArr;
                                        ghb ghbVar2 = ghbVar;
                                        float[] fArr4 = fArr3;
                                        lp3 lp3Var2 = lp3Var;
                                        jp3[] jp3VarArr2 = DictationAsr.a;
                                        if (zArr2[0]) {
                                            return;
                                        }
                                        if (z3) {
                                            new Thread(new kp1(fArr4, lp3Var2, ghbVar2, zArr2, (byte) 13), "DictationAsrFile").start();
                                        } else {
                                            ghbVar2.a(null, null, true);
                                        }
                                    }
                                });
                                shbVar22.G = new wn1(zArr, (byte) 2);
                                if (jzaVar2 == null || jzaVar2 != shbVar22.H) {
                                    return;
                                }
                                jzaVar2.run();
                            }
                        });
                    }
                });
                return;
            }
        }
        b = b(j - 1);
        ohb ohbVar2 = this.w;
        b2 = b(ohbVar2 == null ? ohbVar2.get() : this.u);
        if (i(b2)) {
        }
        if (b2 >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0214 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        boolean z;
        int i;
        phb phbVar;
        String str;
        int i2;
        int i3;
        ArrayList arrayList;
        float f;
        int i4;
        float f2;
        float f3;
        int i5;
        int i6;
        float f4;
        char charAt;
        int i7;
        int i8;
        int i9;
        boolean z2;
        int i10;
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        TreeMap treeMap = this.r;
        Iterator it = treeMap.values().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int[] iArr2 = ((jhb) it.next()).b;
            if (iArr2 != null) {
                i11 += iArr2.length;
            }
        }
        int[] iArr3 = new int[i11];
        int i12 = 0;
        for (jhb jhbVar : treeMap.values()) {
            if (jhbVar.a != null && (iArr = jhbVar.b) != null && iArr.length != 0) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                int length = sb.length();
                sb.append(jhbVar.a);
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 3;
                    int[] iArr4 = jhbVar.b;
                    if (i14 < iArr4.length) {
                        iArr3[i12] = iArr4[i13] + length;
                        iArr3[i12 + 1] = iArr4[i13 + 1] + length;
                        int i15 = i12 + 3;
                        iArr3[i12 + 2] = iArr4[i13 + 2];
                        i12 += 4;
                        iArr3[i15] = iArr4[i14];
                        i13 += 4;
                    }
                }
            }
        }
        String sb2 = sb.toString();
        if (i12 != i11) {
            iArr3 = Arrays.copyOf(iArr3, i12);
        }
        rd1 rd1Var = this.D;
        int i16 = this.F;
        float f5 = this.E;
        int i17 = 1;
        if (i16 > 1) {
            f5 = f5 * i16 * 0.9f;
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = this.B;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        int length2 = iArr3.length / 4;
        if (length2 != 0) {
            float f6 = 0.0f;
            if (rd1Var == null || f5 <= 0.0f) {
                f5 = 36.0f;
            }
            float[] fArr = new float[length2 + 1];
            float[] fArr2 = new float[length2];
            int i18 = 0;
            while (i18 < length2) {
                int i19 = i18 << 2;
                int i20 = iArr3[i19];
                float f7 = f6;
                int i21 = iArr3[i19 + 1];
                if (i18 > 0) {
                    int i22 = iArr3[i19 - 3];
                    fArr2[i18] = i22 >= i20 ? f7 : rd1Var != null ? rd1Var.a(sb2.subSequence(i22, i20)) : i20 - i22;
                }
                int i23 = i18 + 1;
                fArr[i23] = fArr[i18] + fArr2[i18] + (rd1Var != null ? rd1Var.a(sb2.subSequence(i20, i21)) : i21 - i20);
                i18 = i23;
                f6 = f7;
            }
            float f8 = f6;
            ArrayList arrayList4 = new ArrayList();
            int i24 = 0;
            for (int i25 = 0; i25 < length2; i25++) {
                if (i25 != length2 - 1 && h(iArr3, i25) <= 700) {
                    int i26 = i25 << 2;
                    CharSequence subSequence = sb2.subSequence(iArr3[i26], iArr3[i26 + 1]);
                    if (subSequence.length() != 0) {
                        char charAt2 = subSequence.charAt(subSequence.length() - 1);
                        if (charAt2 != '.' && charAt2 != '!' && charAt2 != '?' && charAt2 != 8230 && charAt2 != 12290 && charAt2 != 65281 && charAt2 != 65311 && charAt2 != 1748) {
                        }
                    }
                }
                arrayList4.add(new int[]{i24, i25});
                i24 = i25 + 1;
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                int[] iArr5 = (int[]) arrayList4.get(i27);
                if (iArr5[i17] - iArr5[0] > i17) {
                    z2 = z;
                    i8 = i17;
                } else {
                    int[] iArr6 = i27 > 0 ? (int[]) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    int[] iArr7 = i28 < arrayList4.size() ? (int[]) arrayList4.get(i28) : null;
                    if (iArr6 == null || h(iArr3, iArr6[i17]) > 700) {
                        i8 = i17;
                    } else {
                        i8 = i17;
                        if (q(fArr, fArr2, iArr6[0], iArr5[i8]) <= f5) {
                            i9 = i8;
                            if (iArr7 != null || h(iArr3, iArr5[i8]) > 700) {
                                z2 = z;
                            } else {
                                z2 = z;
                                if (q(fArr, fArr2, iArr5[0], iArr7[i8]) <= f5) {
                                    i10 = i8;
                                    if (i9 == 0 && (i10 == 0 || h(iArr3, iArr6[i8]) <= h(iArr3, iArr5[i8]))) {
                                        iArr6[i8] = iArr5[i8];
                                        arrayList4.remove(i27);
                                        i27 = Math.max(-1, i27 - 2);
                                    } else if (i10 != 0) {
                                        iArr7[0] = iArr5[0];
                                        arrayList4.remove(i27);
                                        i27 = Math.max(-1, i27 - 1);
                                    }
                                }
                            }
                            i10 = 0;
                            if (i9 == 0) {
                            }
                            if (i10 != 0) {
                            }
                        }
                    }
                    i9 = 0;
                    if (iArr7 != null) {
                    }
                    z2 = z;
                    i10 = 0;
                    if (i9 == 0) {
                    }
                    if (i10 != 0) {
                    }
                }
                i27++;
                i17 = i8;
                z = z2;
            }
            boolean z3 = z;
            int i29 = i17;
            int i30 = 0;
            while (true) {
                i = 2;
                if (!z3 || (i7 = i30 + 1) >= arrayList4.size()) {
                    break;
                }
                int[] iArr8 = (int[]) arrayList4.get(i30);
                int[] iArr9 = (int[]) arrayList4.get(i7);
                if (h(iArr3, iArr8[i29]) <= 700 && q(fArr, fArr2, iArr8[0], iArr9[i29]) <= f5) {
                    int i31 = iArr9[i29];
                    if (iArr3[(i31 << 2) + 3] - iArr3[(iArr8[0] << 2) + 2] <= 7000) {
                        iArr8[i29] = i31;
                        arrayList4.remove(i7);
                    }
                }
                i30 = i7;
            }
            ArrayList arrayList5 = new ArrayList();
            int size = arrayList4.size();
            int i32 = 0;
            while (i32 < size) {
                Object obj = arrayList4.get(i32);
                i32++;
                int[] iArr10 = (int[]) obj;
                int i33 = iArr10[0];
                int i34 = iArr10[i29];
                if (i33 == i34 || q(fArr, fArr2, i33, i34) <= f5) {
                    arrayList = arrayList4;
                    f = f5;
                    i4 = size;
                    arrayList5.add(iArr10);
                } else {
                    int i35 = iArr10[0];
                    int i36 = iArr10[i29];
                    int i37 = i36 - i35;
                    int i38 = i;
                    int i39 = i37 + 1;
                    float q = q(fArr, fArr2, i35, i36);
                    int i40 = i37 + 2;
                    arrayList = arrayList4;
                    float[] fArr3 = new float[i40];
                    int i41 = i29;
                    while (i41 < i39) {
                        int i42 = i41;
                        int i43 = ((i35 + i41) - 1) << 2;
                        float f9 = f5;
                        int i44 = size;
                        CharSequence subSequence2 = sb2.subSequence(iArr3[i43], iArr3[i43 + 1]);
                        if (subSequence2.length() != 0 && ((charAt = subSequence2.charAt(subSequence2.length() - 1)) == ',' || charAt == ';' || charAt == ':' || charAt == 8212 || charAt == 8211 || charAt == 1548 || charAt == 12289 || charAt == 65292)) {
                            fArr3[i42] = fArr3[i42] - 0.3f;
                        }
                        fArr3[i42] = fArr3[i42] - ((Math.min(500L, Math.max(0L, h(iArr3, r2))) * 0.3f) / 500.0f);
                        i41 = i42 + 1;
                        f5 = f9;
                        size = i44;
                        i35 = i35;
                        i40 = i40;
                    }
                    f = f5;
                    i4 = size;
                    int i45 = i35;
                    int i46 = i40;
                    int i47 = i38;
                    int max = Math.max(i47, (int) Math.ceil(q / f));
                    while (true) {
                        if (max <= i39) {
                            float f10 = q / max;
                            int i48 = max + 1;
                            int[] iArr11 = new int[i47];
                            iArr11[i29] = i46;
                            iArr11[0] = i48;
                            float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, iArr11);
                            int[] iArr12 = new int[2];
                            iArr12[i29] = i46;
                            iArr12[0] = i48;
                            int[][] iArr13 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr12);
                            int length3 = fArr4.length;
                            int i49 = 0;
                            while (true) {
                                f2 = Float.MAX_VALUE;
                                if (i49 >= length3) {
                                    break;
                                }
                                int i50 = i49;
                                Arrays.fill(fArr4[i50], Float.MAX_VALUE);
                                i49 = i50 + 1;
                            }
                            fArr4[0][0] = f8;
                            int i51 = i29;
                            while (i51 <= max) {
                                int i52 = i51;
                                while (true) {
                                    f3 = f2;
                                    if (i52 <= i39 - (max - i51)) {
                                        int i53 = i51 - 1;
                                        int i54 = i51;
                                        int i55 = i53;
                                        while (i55 < i52) {
                                            if (fArr4[i53][i55] == f3) {
                                                i5 = i55;
                                                i6 = i53;
                                            } else {
                                                i5 = i55;
                                                i6 = i53;
                                                float q2 = q(fArr, fArr2, i45 + i5, (i45 + i52) - 1);
                                                if (q2 > f) {
                                                    f4 = q2;
                                                    if (i52 - i5 > i29) {
                                                    }
                                                } else {
                                                    f4 = q2;
                                                }
                                                float f11 = (f4 - f10) / f;
                                                float f12 = (f11 * f11) + fArr4[i6][i5] + fArr3[i52];
                                                float f13 = (i52 - i5 != 1 || i39 <= max) ? f12 : f12 + 1.0f;
                                                float[] fArr5 = fArr4[i54];
                                                if (f13 < fArr5[i52]) {
                                                    fArr5[i52] = f13;
                                                    iArr13[i54][i52] = i5;
                                                }
                                            }
                                            i55 = i5 + 1;
                                            i53 = i6;
                                            i29 = 1;
                                        }
                                        i52++;
                                        i51 = i54;
                                        f2 = f3;
                                        i29 = 1;
                                    }
                                }
                                i51++;
                                f2 = f3;
                                i29 = 1;
                            }
                            if (fArr4[max][i39] == f2) {
                                max = i48;
                                i47 = 2;
                                i29 = 1;
                            } else {
                                int size2 = arrayList5.size();
                                while (max >= 1) {
                                    int i56 = iArr13[max][i39];
                                    arrayList5.add(size2, new int[]{i45 + i56, (i45 + i39) - 1});
                                    max--;
                                    i39 = i56;
                                }
                            }
                        } else {
                            for (int i57 = i45; i57 <= i36; i57++) {
                                arrayList5.add(new int[]{i57, i57});
                            }
                        }
                    }
                }
                arrayList4 = arrayList;
                f5 = f;
                size = i4;
                i = 2;
                i29 = 1;
            }
            float f14 = f5;
            int i58 = 0;
            while (i58 < arrayList5.size()) {
                int[] iArr14 = (int[]) arrayList5.get(i58);
                if (iArr14[0] == iArr14[1]) {
                    int[] iArr15 = i58 > 0 ? (int[]) arrayList5.get(i58 - 1) : null;
                    int i59 = i58 + 1;
                    int[] iArr16 = i59 < arrayList5.size() ? (int[]) arrayList5.get(i59) : null;
                    boolean z4 = iArr15 != null && h(iArr3, iArr15[1]) <= 700 && q(fArr, fArr2, iArr15[0], iArr14[1]) <= f14;
                    boolean z5 = iArr16 != null && h(iArr3, iArr14[1]) <= 700 && q(fArr, fArr2, iArr14[0], iArr16[1]) <= f14;
                    if (z4 && (!z5 || h(iArr3, iArr15[1]) <= h(iArr3, iArr14[1]))) {
                        iArr15[1] = iArr14[1];
                        i3 = i58 - 1;
                        arrayList5.remove(i58);
                    } else if (z5) {
                        iArr16[0] = iArr14[0];
                        i3 = i58 - 1;
                        arrayList5.remove(i58);
                    }
                    i58 = i3;
                }
                i58++;
            }
            char c = 1;
            int size3 = arrayList5.size();
            int i60 = 0;
            while (i60 < size3) {
                Object obj2 = arrayList5.get(i60);
                i60++;
                int[] iArr17 = (int[]) obj2;
                int i61 = iArr17[0];
                int i62 = iArr17[c];
                int i63 = i61 << 2;
                long j = iArr3[i63 + 2];
                int i64 = 0;
                while (true) {
                    if (i64 >= arrayList3.size()) {
                        phbVar = null;
                        break;
                    } else {
                        if (((phb) arrayList3.get(i64)).a == j) {
                            phbVar = (phb) arrayList3.get(i64);
                            break;
                        }
                        i64++;
                    }
                }
                if (phbVar == null) {
                    phbVar = new phb();
                    phbVar.a = j;
                }
                int i65 = i62 << 2;
                phbVar.b = iArr3[i65 + 3] + 300;
                if (phbVar.e) {
                    str = sb2;
                    i2 = size3;
                    c = 1;
                } else {
                    String substring = sb2.substring(iArr3[i63], iArr3[i65 + 1]);
                    CharSequence charSequence = phbVar.c;
                    if (charSequence == null || !substring.contentEquals(charSequence)) {
                        phbVar.c = substring;
                    }
                    c = 1;
                    int[] iArr18 = new int[((i62 - i61) + 1) << 2];
                    int i66 = i61;
                    while (i66 <= i62) {
                        int i67 = (i66 - i61) << 2;
                        int i68 = i66 << 2;
                        iArr18[i67] = iArr3[i68] - iArr3[i63];
                        iArr18[i67 + 1] = iArr3[i68 + 1] - iArr3[i63];
                        iArr18[i67 + 2] = iArr3[i68 + 2];
                        iArr18[i67 + 3] = iArr3[i68 + 3];
                        i66++;
                        size3 = size3;
                        sb2 = sb2;
                    }
                    str = sb2;
                    i2 = size3;
                    phbVar.d = iArr18;
                }
                arrayList2.add(phbVar);
                size3 = i2;
                sb2 = str;
            }
            int i69 = 0;
            while (true) {
                int i70 = i69 + 1;
                if (i70 >= arrayList2.size()) {
                    break;
                }
                ((phb) arrayList2.get(i69)).b = Math.max(((phb) arrayList2.get(i69)).a, Math.min(((phb) arrayList2.get(i69)).b, ((phb) arrayList2.get(i70)).a));
                i69 = i70;
            }
        }
        nhb nhbVar = this.C;
        if (nhbVar != null) {
            nhbVar.a(arrayList2);
        }
    }

    public final void m(rd1 rd1Var, float f, int i) {
        boolean z = (this.D == null || (f == this.E && i == this.F)) ? false : true;
        this.D = rd1Var;
        this.E = f;
        this.F = Math.max(1, i);
        if (!z || this.r.isEmpty()) {
            return;
        }
        l();
    }

    public final void n(long j, long j2, nhb nhbVar) {
        this.C = nhbVar;
        if (this.f != null) {
            this.u = j;
            this.v = j2;
            this.x = true;
            this.A = false;
            ArrayList arrayList = this.B;
            if (!arrayList.isEmpty()) {
                nhbVar.a(arrayList);
            }
            j();
        }
    }

    public final void o() {
        this.g++;
        wn1 wn1Var = this.G;
        if (wn1Var != null) {
            wn1Var.run();
            this.G = null;
        }
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean != null && !this.m) {
            atomicBoolean.set(true);
            this.n = null;
        }
        if (!this.m) {
            this.l = -1;
        }
        Iterator it = this.r.values().iterator();
        while (it.hasNext()) {
            if (!((jhb) it.next()).c) {
                it.remove();
            }
        }
        this.y = false;
        this.x = false;
        p();
        this.C = null;
    }

    public final void p() {
        jza jzaVar = this.H;
        if (jzaVar != null) {
            DictationAsr.h0(jzaVar);
            this.H = null;
            nhb nhbVar = this.C;
            if (nhbVar != null) {
                nhbVar.c(0L, 0L, false);
            }
        }
    }

    public shb(File file, long j, long j2, ct0 ct0Var) {
        qq4 qq4Var = new qq4(file.getAbsolutePath(), file, (byte) 27);
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.k = new HashMap();
        this.l = -1;
        this.q = true;
        this.r = new TreeMap();
        this.s = new HashMap();
        this.t = Long.MAX_VALUE;
        this.B = new ArrayList();
        this.F = 1;
        this.I = new aua((Object) this, (byte) 7);
        this.i = false;
        this.c = qq4Var;
        this.e = ct0Var;
        this.u = j;
        this.v = j2;
        String str = qq4Var.c() + "|" + j;
        this.b = str;
        if (str.equals(K)) {
            this.f = L;
        } else {
            new Thread(new w40((Object) this, j, j2, (Object) qq4Var, (byte) 16), "StoryCaptions").start();
        }
    }
}
