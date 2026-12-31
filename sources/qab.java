// default package

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.lang.Character;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class qab {
    public static String T;
    public static oh2 U;
    public boolean A;
    public boolean B;
    public boolean C;
    public final ArrayList D;
    public kab E;
    public fd1 F;
    public float G;
    public int H;
    public q8b I;
    public w7b J;
    public final o6a K;
    public String L;
    public boolean M;
    public final HashMap N;
    public zv5 O;
    public int P;
    public boolean Q;
    public long R;
    public final Set a;
    public final String b;
    public final nab c;
    public int d;
    public final Runnable e;
    public oh2 f;
    public go3 g;
    public int h;
    public boolean i;
    public final boolean j;
    public final d82 k;
    public final HashMap l;
    public int m;
    public boolean n;
    public AtomicBoolean o;
    public final AtomicBoolean p;
    public cof q;
    public ArrayList r;
    public boolean s;
    public final TreeMap t;
    public final HashMap u;
    public long v;
    public long w;
    public long x;
    public lab y;
    public boolean z;
    public static final long[] S = {30000, 90000};
    public static final int V = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 2));

    public qab(nab nabVar, lab labVar, String str, d82 d82Var, Runnable runnable) {
        oh2 w0;
        io3 io3Var;
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.l = new HashMap();
        this.m = -1;
        this.p = new AtomicBoolean();
        int i = 1;
        this.s = true;
        this.t = new TreeMap();
        this.u = new HashMap();
        this.v = Long.MAX_VALUE;
        this.D = new ArrayList();
        this.H = 1;
        this.K = new o6a(this, (byte) 11);
        this.N = new HashMap();
        this.c = nabVar;
        this.e = runnable;
        this.k = d82Var;
        this.y = labVar;
        this.j = true;
        this.d = 1;
        this.b = nabVar.n().concat("|0");
        byte b = 0;
        if (str != null) {
            io3[] io3VarArr = DictationAsr.a;
            boolean[] zArr = {false};
            oh2 oh2Var = null;
            if (!TextUtils.isEmpty(str) && (w0 = DictationAsr.w0(null)) != null) {
                zArr[0] = true;
                boolean startsWith = str.startsWith("-");
                String[] split = (startsWith ? str.substring(1) : str).split(",");
                oh2 A0 = DictationAsr.A0(split[0], w0, true);
                if (A0 != null && (!startsWith || (!"other".equals(split[0]) && !"nospeech".equals(split[0])))) {
                    StringBuilder sb = new StringBuilder((String) A0.c);
                    while (true) {
                        int length = split.length;
                        io3Var = (io3) A0.b;
                        if (i >= length) {
                            break;
                        }
                        if (io3Var.c(split[i]) && !DictationAsr.K(sb.toString(), split[i])) {
                            sb.append(',');
                            sb.append(split[i]);
                        }
                        i++;
                    }
                    oh2Var = new oh2((Object) io3Var, (Object) sb.toString(), w0.d, (byte) 10);
                }
            }
            if (zArr[0]) {
                StringBuilder p = qp8.p("Dictation: captions: heard before, ", str, " → ");
                p.append(oh2Var != null ? oh2Var : "no model");
                qe4.b(p.toString());
                if (oh2Var != null) {
                    pm.h3(new w9b(this, oh2Var, b));
                    return;
                }
                return;
            }
        }
        if (this.b.equals(T)) {
            pm.h3(new w9b(this, U, b));
        } else {
            g(c(labVar.get()), 0);
        }
    }

    public static float E(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public static int c(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    public static float[] d(nab nabVar, long j, long j2, long[] jArr, qab qabVar, AtomicBoolean atomicBoolean) {
        long j3 = 600000 + j;
        if (j2 > j) {
            j3 = Math.min(j2, j3);
        }
        fab fabVar = new fab(nabVar, j, j3, qabVar, atomicBoolean);
        try {
            if (fabVar.b != null) {
                float[] fArr = new float[480000];
                int i = 0;
                while (i < 9680000) {
                    if (atomicBoolean != null && atomicBoolean.get()) {
                        break;
                    }
                    if (fArr.length - i < 16000) {
                        fArr = Arrays.copyOf(fArr, Math.min(9680000, Math.max(fArr.length << 1, i + qd1.AUDIO_CONTENT_SAMPLING_RATE)));
                    }
                    int c = fabVar.c(i, Math.min(80000, fArr.length - i), fArr);
                    if (c <= 0) {
                        break;
                    }
                    i += c;
                }
                if ((atomicBoolean == null || !atomicBoolean.get()) && i != 0) {
                    long j4 = fabVar.w;
                    jArr[0] = j4 >= 0 ? j4 / 1000 : fabVar.x;
                    float[] copyOf = Arrays.copyOf(fArr, i);
                    fabVar.close();
                    return copyOf;
                }
            }
            fabVar.close();
            return null;
        } finally {
        }
    }

    public static boolean h(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return false;
        }
        char charAt = charSequence.charAt(charSequence.length() - 1);
        return charAt == '.' || charAt == '!' || charAt == '?' || charAt == 8230 || charAt == 12290 || charAt == 65281 || charAt == 65311 || charAt == 1748;
    }

    public static k49 k(Uri uri) {
        Long B = uri == null ? null : Utilities.B(uri.getQueryParameter("size"));
        if (B == null || B.longValue() <= 0) {
            return null;
        }
        return new k49(uri, B, (byte) 12);
    }

    public static long l(int[] iArr, int i) {
        return iArr[((i + 1) << 2) + 2] - iArr[(i << 2) + 3];
    }

    public static int s(int i, int i2, float[] fArr) {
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

    public static String u(gab gabVar, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(gabVar.b[(iArr[0] << 2) + 2]);
        sb.append("|");
        String str = gabVar.a;
        int[] iArr2 = gabVar.b;
        sb.append(str.substring(iArr2[iArr[0] << 2], iArr2[(iArr[1] << 2) + 1]));
        return sb.toString();
    }

    public static ArrayList v(gab gabVar) {
        int[] iArr;
        int i;
        ArrayList arrayList = new ArrayList();
        if (gabVar.a != null && (iArr = gabVar.b) != null) {
            int length = iArr.length / 4;
            int i2 = 0;
            while (i < length) {
                if (i != length - 1) {
                    String str = gabVar.a;
                    int i3 = i << 2;
                    if (!h(str.subSequence(gabVar.b[i3], Math.min(str.length(), gabVar.b[i3 + 1])))) {
                        int[] iArr2 = gabVar.b;
                        i = (((long) (iArr2[((i + 1) << 2) + 2] - iArr2[i3 + 3])) <= 1200 && (i - i2) + 1 < 40) ? i + 1 : 0;
                    }
                }
                arrayList.add(new int[]{i2, i});
                i2 = i + 1;
            }
        }
        return arrayList;
    }

    public final void A() {
        this.h++;
        this.P++;
        this.Q = false;
        zv5 zv5Var = this.O;
        if (zv5Var != null) {
            zv5Var.run();
            this.O = null;
        }
        q8b q8bVar = this.I;
        if (q8bVar != null) {
            q8bVar.run();
            this.I = null;
        }
        AtomicBoolean atomicBoolean = this.o;
        if (atomicBoolean != null && !this.n) {
            atomicBoolean.set(true);
            this.o = null;
        }
        if (!this.n) {
            this.m = -1;
        }
        Iterator it = this.t.values().iterator();
        while (it.hasNext()) {
            if (!((gab) it.next()).c) {
                it.remove();
            }
        }
        this.A = false;
        this.z = false;
        B();
        this.E = null;
    }

    public final void B() {
        w7b w7bVar = this.J;
        if (w7bVar != null) {
            DictationAsr.t0(w7bVar);
            this.J = null;
            kab kabVar = this.E;
            if (kabVar != null) {
                kabVar.p(0L, 0L, false);
            }
        }
    }

    public final String C() {
        oh2 oh2Var = this.f;
        if (oh2Var == null) {
            return null;
        }
        return LocalTranslate.i(oh2Var.o());
    }

    public final TreeMap D(String str) {
        HashMap hashMap = this.N;
        TreeMap treeMap = (TreeMap) hashMap.get(str);
        if (treeMap != null) {
            return treeMap;
        }
        TreeMap treeMap2 = new TreeMap();
        hashMap.put(str, treeMap2);
        return treeMap2;
    }

    public final void a() {
        if (this.r == null || this.f == null) {
            return;
        }
        String p = p();
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jab jabVar = (jab) obj;
            if (p.equals(jabVar.b)) {
                if (jabVar.h) {
                    Integer valueOf = Integer.valueOf(jabVar.a);
                    TreeMap treeMap = this.t;
                    if (!treeMap.containsKey(valueOf)) {
                        this.l.remove(Integer.valueOf(jabVar.a));
                        gab gabVar = new gab();
                        gabVar.a = jabVar.f;
                        gabVar.b = jabVar.g;
                        gabVar.c = true;
                        treeMap.put(Integer.valueOf(jabVar.a), gabVar);
                        long j = jabVar.c;
                        HashMap hashMap = this.u;
                        if (j >= 0) {
                            hashMap.put(Integer.valueOf(jabVar.a), Long.valueOf(jabVar.c));
                        }
                        if (jabVar.d >= 0) {
                            hashMap.put(Integer.valueOf(jabVar.a + 1), Long.valueOf(jabVar.d));
                        }
                        long j2 = jabVar.e;
                        if (j2 >= 0) {
                            this.v = Math.min(this.v, Math.max(j2, 1L));
                        }
                        if (jabVar.f != null) {
                            this.B = true;
                        }
                        i++;
                    }
                } else if (!TextUtils.isEmpty(jabVar.i)) {
                    TreeMap D = D(jabVar.i);
                    if (!D.containsKey(Integer.valueOf(jabVar.a)) || !((pab) D.get(Integer.valueOf(jabVar.a))).d) {
                        pab pabVar = new pab();
                        pabVar.b = jabVar.f;
                        pabVar.c = jabVar.g;
                        pabVar.d = true;
                        D.put(Integer.valueOf(jabVar.a), pabVar);
                        if (jabVar.i.equals(this.L)) {
                            i++;
                        }
                    }
                }
            }
        }
        this.r = null;
        if (i > 0) {
            t();
        }
        r();
    }

    public final void b(int i, gab gabVar, pab pabVar) {
        int i2;
        ArrayList arrayList;
        HashMap hashMap;
        StringBuilder sb;
        int i3;
        boolean z = pabVar.d;
        HashMap hashMap2 = pabVar.a;
        if (z) {
            return;
        }
        ArrayList v = v(gabVar);
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        int size = v.size();
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6 = i2) {
            Object obj = v.get(i6);
            i2 = i6 + 1;
            int[] iArr = (int[]) obj;
            String str = (String) hashMap2.get(u(gabVar, iArr));
            if (str == null) {
                break;
            }
            int i7 = i5 + 1;
            int[] iArr2 = gabVar.b;
            int i8 = i4;
            long j = iArr2[(iArr[i4] << 2) + 2];
            long j2 = iArr2[(iArr[1] << 2) + 3];
            if (str.isEmpty()) {
                arrayList = v;
                hashMap = hashMap2;
                sb = sb2;
                i3 = size;
            } else {
                if (sb2.length() > 0) {
                    sb2.append(' ');
                }
                int length = sb2.length();
                sb2.append(str);
                arrayList = v;
                ArrayList arrayList3 = new ArrayList();
                hashMap = hashMap2;
                int length2 = str.length();
                sb = sb2;
                int i9 = i8;
                while (i9 < length2) {
                    while (i9 < length2) {
                        if (Character.isWhitespace(str.charAt(i9))) {
                            i9++;
                        } else {
                            int i10 = size;
                            int i11 = i9;
                            while (i9 < length2 && !Character.isWhitespace(str.charAt(i9))) {
                                int codePointAt = str.codePointAt(i9);
                                int charCount = Character.charCount(codePointAt);
                                long j3 = j;
                                Character.UnicodeBlock of = Character.UnicodeBlock.of(codePointAt);
                                if ((Character.isIdeographic(codePointAt) || of == Character.UnicodeBlock.HIRAGANA || of == Character.UnicodeBlock.KATAKANA) && i9 > i11) {
                                    arrayList3.add(new int[]{i11, i9});
                                    i11 = i9;
                                }
                                i9 += charCount;
                                Character.UnicodeBlock of2 = Character.UnicodeBlock.of(codePointAt);
                                if (Character.isIdeographic(codePointAt) || of2 == Character.UnicodeBlock.HIRAGANA || of2 == Character.UnicodeBlock.KATAKANA) {
                                    while (i9 < length2 && !Character.isWhitespace(str.charAt(i9)) && !Character.isLetterOrDigit(str.codePointAt(i9))) {
                                        i9 += Character.charCount(str.codePointAt(i9));
                                    }
                                    arrayList3.add(new int[]{i11, i9});
                                    i11 = i9;
                                }
                                j = j3;
                            }
                            long j4 = j;
                            if (i9 > i11) {
                                arrayList3.add(new int[]{i11, i9});
                            }
                            size = i10;
                            j = j4;
                        }
                    }
                    break;
                }
                i3 = size;
                long j5 = j;
                int size2 = arrayList3.size();
                int i12 = i8;
                int i13 = i12;
                while (i13 < size2) {
                    Object obj2 = arrayList3.get(i13);
                    i13++;
                    int[] iArr3 = (int[]) obj2;
                    i12 += iArr3[1] - iArr3[i8];
                }
                if (i12 > 0) {
                    long j6 = 1;
                    long max = Math.max(1L, j2 - j5);
                    int size3 = arrayList3.size();
                    int i14 = i8;
                    int i15 = i14;
                    while (i15 < size3) {
                        Object obj3 = arrayList3.get(i15);
                        i15++;
                        int[] iArr4 = (int[]) obj3;
                        long j7 = j6;
                        ArrayList arrayList4 = arrayList3;
                        long j8 = i12;
                        long j9 = ((i14 * max) / j8) + j5;
                        int i16 = iArr4[1];
                        int i17 = iArr4[i8];
                        int i18 = (i16 - i17) + i14;
                        arrayList2.add(new int[]{length + i17, length + i16, (int) j9, (int) Math.max(j9 + j7, ((i18 * max) / j8) + j5)});
                        i14 = i18;
                        arrayList3 = arrayList4;
                        j6 = j7;
                        size3 = size3;
                        i2 = i2;
                        i12 = i12;
                    }
                }
            }
            i4 = i8;
            i5 = i7;
            v = arrayList;
            hashMap2 = hashMap;
            sb2 = sb;
            size = i3;
        }
        ArrayList arrayList5 = v;
        HashMap hashMap3 = hashMap2;
        StringBuilder sb3 = sb2;
        int i19 = i4;
        int[] iArr5 = new int[arrayList2.size() << 2];
        int i20 = i19;
        while (i20 < arrayList2.size()) {
            System.arraycopy(arrayList2.get(i20), i19, iArr5, i20 << 2, 4);
            i20++;
            i19 = 0;
        }
        pabVar.b = i5 > 0 ? sb3.toString() : null;
        pabVar.c = iArr5;
        if (gabVar.c && i5 == arrayList5.size()) {
            pabVar.d = true;
            hashMap3.clear();
            if (this.q == null || this.L == null) {
                return;
            }
            jab jabVar = new jab();
            jabVar.a = i;
            jabVar.b = p();
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap4 = this.u;
            Long l = (Long) hashMap4.get(valueOf);
            Long l2 = (Long) hashMap4.get(Integer.valueOf(i + 1));
            jabVar.c = l != null ? l.longValue() : -1L;
            jabVar.d = l2 != null ? l2.longValue() : -1L;
            long j10 = this.v;
            jabVar.e = j10 != Long.MAX_VALUE ? j10 : -1L;
            jabVar.f = pabVar.b;
            jabVar.g = pabVar.c;
            jabVar.h = false;
            jabVar.i = this.L;
            cof cofVar = this.q;
            wi7 wi7Var = cofVar.a;
            wi7Var.a.b(new tc2(wi7Var, cofVar.b, cofVar.c, jabVar, cofVar.d));
        }
    }

    public final float[] e(nab nabVar, long j, long j2, long[] jArr, AtomicBoolean atomicBoolean) {
        int length;
        int i;
        long j3 = j2 - j;
        int max = (int) Math.max(1L, Math.min(V, j3 / 5000));
        if (max < 2) {
            return d(nabVar, j, j2, jArr, this, atomicBoolean);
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
            Thread thread = new Thread(new cv((Object) this, (Object) fArr, i4, (Object) nabVar, (Object) jArr2, (Object) jArr3, (Object) atomicBoolean, (byte) 19), "StoryCaptions");
            threadArr[i4] = thread;
            thread.start();
        }
        jArr3[0] = jArr;
        try {
            fArr[0] = d(nabVar, j, jArr2[1], jArr, this, atomicBoolean);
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
                            return d(nabVar, j, j2, jArr, this, atomicBoolean);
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
                return d(nabVar, j, j2, jArr, this, atomicBoolean);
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
        this.i = true;
        this.q = null;
        AtomicBoolean atomicBoolean = this.o;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        this.p.set(true);
        pm.r(this.K);
        this.l.clear();
        A();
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
        this.m = i;
        this.n = true;
        qt2 qt2Var = new qt2(this, i, SystemClock.elapsedRealtime(), i2);
        iab iabVar = (iab) this.l.remove(Integer.valueOf(i));
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.o = iabVar != null ? null : atomicBoolean;
        if (this.j) {
            o6a o6aVar = this.K;
            pm.r(o6aVar);
            pm.i3(o6aVar, 100L);
        }
        long j = i * 30000;
        new Thread(new pd7(this, iabVar, qt2Var, j, 30000 + j, atomicBoolean, i), "StoryCaptions").start();
    }

    public final long i(long j, long j2) {
        String str;
        int i;
        qab qabVar = this;
        long j3 = 300000;
        long min = Math.min(j2 > j ? j2 : Long.MAX_VALUE, qabVar.c.j() ? j + 300000 : Long.MAX_VALUE);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = j;
        int i2 = 0;
        while (j4 < min && !qabVar.i) {
            long[] jArr = {j4};
            long j5 = j3;
            str = " ms";
            final float[] d = d(qabVar.c, j4, Math.min(j4 + 3000, min), jArr, qabVar, qabVar.p);
            i = i2 + 1;
            if (d == null) {
                break;
            }
            final int length = d.length;
            int i3 = -1;
            if (DictationLid.c != 0) {
                try {
                    i3 = ((Integer) DictationLid.a.submit(new Callable() { // from class: gp3
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return DictationLid.f(length, d);
                        }
                    }).get()).intValue();
                } catch (Exception unused) {
                }
            }
            if (i3 < 0) {
                qe4.b("Dictation: captions: no Silero VAD to look for speech with");
                return -2L;
            }
            long j6 = j4;
            if (i3 >= 1000) {
                qe4.b("Dictation: captions: speech at " + jArr[0] + " ms (" + i3 + " ms of it), found by " + i + " probes from " + j + " ms in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
                return jArr[0];
            }
            qabVar = this;
            j3 = j5;
            j4 = j6 + (j6 - j < j5 ? 15000L : 45000L);
            i2 = i;
        }
        str = " ms";
        i = i2;
        qe4.b("Dictation: captions: no speech from " + j + " ms, " + i + " probes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, float[] fArr, final hab habVar, long j, long[] jArr, long[] jArr2, long j2, AtomicBoolean atomicBoolean, int i2) {
        an1 an1Var;
        kab kabVar;
        HashMap hashMap = this.u;
        final ArrayList arrayList = null;
        Object[] objArr = 0;
        this.o = null;
        long j3 = jArr2[0];
        if (j3 != Long.MAX_VALUE) {
            this.v = Math.min(this.v, Math.max(j3, 1L));
        }
        gab gabVar = new gab();
        this.t.put(Integer.valueOf(i), gabVar);
        byte b = 1;
        if (fArr == null && habVar == null) {
            gabVar.c = true;
            this.A = false;
            if (this.m == i) {
                this.m = -1;
            }
            if (i != 0 || this.v > 1 || this.B || (kabVar = this.E) == null) {
                q();
                return;
            } else {
                this.z = false;
                kabVar.q();
                return;
            }
        }
        hashMap.put(Integer.valueOf(i), Long.valueOf(j));
        if (habVar == null && jArr[0] < this.v) {
            hashMap.put(Integer.valueOf(i + 1), Long.valueOf(jArr[0]));
        }
        long j4 = i == 0 ? Long.MIN_VALUE : j;
        io3 io3Var = (io3) this.f.b;
        if (this.E != null && this.J == null && !DictationAsr.S(io3Var) && !DictationAsr.N(io3Var)) {
            w7b w7bVar = new w7b((Object) this, (Object) io3Var, (Object) new long[2], (byte) 3);
            this.J = w7bVar;
            DictationAsr.p(w7bVar);
        }
        w7b w7bVar2 = this.J;
        final x9b x9bVar = new x9b(this, i2, jArr2, gabVar, jArr, j2, j4, i);
        final oh2 oh2Var = this.f;
        final go3 go3Var = this.g;
        if (habVar != null) {
            io3[] io3VarArr = DictationAsr.a;
            final boolean[] zArr = {false};
            DictationAsr.O0((io3) oh2Var.b, true, new jo3() { // from class: zn3
                @Override // jo3
                public final void a(boolean z) {
                    boolean[] zArr2 = zArr;
                    hab habVar2 = habVar;
                    x9b x9bVar2 = x9bVar;
                    ArrayList arrayList2 = arrayList;
                    oh2 oh2Var2 = oh2Var;
                    go3 go3Var2 = go3Var;
                    io3[] io3VarArr2 = DictationAsr.a;
                    if (zArr2[0]) {
                        if (habVar2 != null) {
                            habVar2.close();
                        }
                    } else {
                        if (z) {
                            new Thread(new vb7((Object) arrayList2, (Object) habVar2, (Object) oh2Var2, (Object) go3Var2, (Object) x9bVar2, (Object) zArr2, (byte) 10), "DictationAsrFile").start();
                            return;
                        }
                        if (habVar2 != null) {
                            habVar2.close();
                        }
                        x9bVar2.a(null, null, true);
                    }
                }
            });
            an1Var = new an1(zArr, b);
        } else {
            io3[] io3VarArr2 = DictationAsr.a;
            final ArrayList arrayList2 = new ArrayList(1);
            if (fArr != null && fArr.length > 0) {
                arrayList2.add(fArr);
            }
            final boolean[] zArr2 = {false};
            io3 io3Var2 = (io3) oh2Var.b;
            final Object[] objArr2 = objArr == true ? 1 : 0;
            DictationAsr.O0(io3Var2, true, new jo3() { // from class: zn3
                @Override // jo3
                public final void a(boolean z) {
                    boolean[] zArr22 = zArr2;
                    hab habVar2 = objArr2;
                    x9b x9bVar2 = x9bVar;
                    ArrayList arrayList22 = arrayList2;
                    oh2 oh2Var2 = oh2Var;
                    go3 go3Var2 = go3Var;
                    io3[] io3VarArr22 = DictationAsr.a;
                    if (zArr22[0]) {
                        if (habVar2 != null) {
                            habVar2.close();
                        }
                    } else {
                        if (z) {
                            new Thread(new vb7((Object) arrayList22, (Object) habVar2, (Object) oh2Var2, (Object) go3Var2, (Object) x9bVar2, (Object) zArr22, (byte) 10), "DictationAsrFile").start();
                            return;
                        }
                        if (habVar2 != null) {
                            habVar2.close();
                        }
                        x9bVar2.a(null, null, true);
                    }
                }
            });
            an1Var = new an1(zArr2, b);
        }
        this.I = new q8b(atomicBoolean, an1Var, (byte) 13);
        if (w7bVar2 == null || w7bVar2 != this.J) {
            return;
        }
        w7bVar2.run();
    }

    public final void m(int i, iab iabVar, oh2 oh2Var, String str) {
        if (this.i || this.f != null) {
            return;
        }
        d82 d82Var = this.k;
        if (oh2Var == null) {
            if (str == null || d82Var == null) {
                return;
            }
            d82Var.a(str);
            return;
        }
        if (str != null) {
            T = this.b;
            U = oh2Var;
        }
        this.f = oh2Var;
        a();
        if (iabVar != null && iabVar.a != null && !n(i)) {
            this.l.put(Integer.valueOf(i), iabVar);
        }
        if (str != null && d82Var != null) {
            d82Var.a(str);
        }
        Runnable runnable = this.e;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final boolean n(int i) {
        gab gabVar = (gab) this.t.get(Integer.valueOf(i));
        return (gabVar != null && gabVar.c) || ((long) i) * 30000 >= this.v;
    }

    public final boolean o(long j) {
        if (this.z && !this.i && this.L != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - this.R >= 250) {
                this.R = elapsedRealtime;
                r();
            }
        }
        if (!this.z || this.i || n(c(j))) {
            return false;
        }
        q();
        return true;
    }

    public final String p() {
        oh2 oh2Var = this.f;
        StringBuilder sb = new StringBuilder();
        io3 io3Var = (io3) oh2Var.b;
        sb.append(io3Var.a);
        sb.append(":");
        sb.append(io3Var.a((String) oh2Var.c));
        return "1/30000/1500/".concat(sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        int c;
        int c2;
        int i;
        int i2;
        long j;
        long j2;
        float[] fArr;
        int i3;
        long j3;
        long j4;
        int i4;
        long s;
        kab kabVar;
        if (!this.z || this.A || this.i || this.f == null || !this.s) {
            return;
        }
        int c3 = c(this.w);
        long j5 = this.x;
        if (j5 <= this.w) {
            j5 = this.v;
            if (j5 == Long.MAX_VALUE) {
                c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                lab labVar = this.y;
                c2 = c(labVar == null ? labVar.get() : this.w);
                if (n(c2)) {
                    i = c2;
                } else {
                    int i5 = -1;
                    if (this.d >= 0) {
                        for (int i6 = c2 + 1; i6 <= this.d + c2 && i5 < 0 && i6 * 30000 < this.v; i6++) {
                            if (!n(i6)) {
                                i5 = i6;
                            }
                        }
                    } else {
                        for (int max = Math.max(c3, c2); max <= c && i5 < 0 && max * 30000 < this.v; max++) {
                            if (!n(max)) {
                                i5 = max;
                            }
                        }
                        while (c3 < c2 && c3 <= c && i5 < 0) {
                            if (!n(c3)) {
                                i5 = c3;
                            }
                            c3++;
                        }
                    }
                    i = i5;
                }
                if (i >= 0) {
                    if (this.C || (kabVar = this.E) == null) {
                        return;
                    }
                    this.C = true;
                    kabVar.m(this.D);
                    return;
                }
                this.A = true;
                this.m = i;
                this.n = false;
                if (!DictationAsr.S((io3) this.f.b) && DictationAsr.N((io3) this.f.b)) {
                    DictationAsr.O0((io3) this.f.b, false, new cc6());
                }
                final int i7 = this.h;
                final long j6 = i * 30000;
                final long j7 = 30000 + j6;
                Integer valueOf = Integer.valueOf(i);
                HashMap hashMap = this.u;
                final Long l = (Long) hashMap.get(valueOf);
                final Long l2 = (Long) hashMap.get(Integer.valueOf(i + 1));
                iab iabVar = (iab) this.l.remove(Integer.valueOf(i));
                if (iabVar == null) {
                    final AtomicBoolean atomicBoolean = new AtomicBoolean();
                    this.o = atomicBoolean;
                    if (this.j) {
                        o6a o6aVar = this.K;
                        pm.r(o6aVar);
                        pm.i3(o6aVar, 100L);
                    }
                    final long max2 = Math.max(0L, j6 - 3500);
                    final long j8 = 33500 + j6;
                    final int i8 = i;
                    new Thread(new Runnable() { // from class: z9b
                        /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
                        /* JADX WARN: Removed duplicated region for block: B:59:0x01ba  */
                        /* JADX WARN: Removed duplicated region for block: B:62:0x01bf  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            long j9;
                            AtomicBoolean atomicBoolean2;
                            fab fabVar;
                            long j10;
                            int max3;
                            boolean z;
                            fab fabVar2;
                            int i9;
                            long s2;
                            long j11;
                            int c4;
                            final qab qabVar = qab.this;
                            final long j12 = max2;
                            long j13 = j8;
                            AtomicBoolean atomicBoolean3 = atomicBoolean;
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            try {
                                fabVar = new fab(qabVar.c, j12, j13, qabVar, atomicBoolean3);
                                j9 = j13;
                                atomicBoolean2 = atomicBoolean3;
                                try {
                                } catch (Throwable th) {
                                    th = th;
                                    qe4.e("Dictation: captions: can't hear the video", th);
                                    if (fabVar != null) {
                                        fabVar.close();
                                    }
                                    fabVar = null;
                                    final int i10 = i7;
                                    final int i11 = i8;
                                    final long j14 = j6;
                                    final long j15 = j7;
                                    if (fabVar != null) {
                                    }
                                    pm.h3(new qb7(qabVar, i10, atomicBoolean2.get(), i11, j14, j15, j12));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j9 = j13;
                                atomicBoolean2 = atomicBoolean3;
                                fabVar = null;
                            }
                            if (!(fabVar.b != null)) {
                                fabVar.close();
                                fabVar = null;
                            }
                            final int i102 = i7;
                            final int i112 = i8;
                            final long j142 = j6;
                            final long j152 = j7;
                            if (fabVar != null) {
                                if (!atomicBoolean2.get()) {
                                    Long l3 = l;
                                    if (i112 == 0) {
                                        max3 = 80000;
                                        j10 = elapsedRealtime;
                                    } else {
                                        j10 = elapsedRealtime;
                                        max3 = (int) Math.max(80000L, (((l3 != null ? l3.longValue() : j142 + 2000) - j12) + 1000) << 4);
                                    }
                                    float[] fArr2 = new float[max3];
                                    int i12 = 0;
                                    while (!atomicBoolean2.get() && i12 < max3) {
                                        try {
                                            c4 = fabVar.c(i12, max3 - i12, fArr2);
                                        } catch (Throwable th3) {
                                            qe4.e("Dictation: captions: initial chunk decode failed", th3);
                                        }
                                        if (c4 <= 0) {
                                            z = true;
                                            break;
                                        }
                                        i12 += c4;
                                    }
                                    z = false;
                                    if (atomicBoolean2.get()) {
                                        fabVar.close();
                                        pm.h3(new y9b(qabVar, i102, i112, (byte) 1));
                                        return;
                                    }
                                    if (i12 == 0) {
                                        fabVar.close();
                                        pm.h3(new Runnable() { // from class: bab
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                qab qabVar2 = qab.this;
                                                if (qabVar2.i) {
                                                    return;
                                                }
                                                int i13 = qabVar2.h;
                                                int i14 = i102;
                                                if (i14 == i13) {
                                                    long[] jArr = {j152};
                                                    long[] jArr2 = {j12};
                                                    int i15 = i112;
                                                    long j16 = j142;
                                                    qabVar2.j(i15, null, null, j16, jArr, jArr2, j16, null, i14);
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    long j16 = fabVar.w;
                                    long j17 = j16 >= 0 ? j16 / 1000 : fabVar.x;
                                    int i13 = i12 / 16;
                                    long j18 = i13 + j17;
                                    if (i112 == 0) {
                                        fabVar2 = fabVar;
                                        i9 = i102;
                                        s2 = j17;
                                    } else if (l3 != null) {
                                        s2 = l3.longValue();
                                        fabVar2 = fabVar;
                                        i9 = i102;
                                    } else {
                                        fabVar2 = fabVar;
                                        i9 = i102;
                                        s2 = j17 + (qab.s(((int) ((j142 - 2000) - j17)) << 4, Math.min(i12, ((int) ((j142 + 2000) - j17)) << 4), fArr2) / 16);
                                    }
                                    final long max4 = Math.max(j17, Math.min(j18, s2));
                                    long j19 = i12;
                                    fab fabVar3 = fabVar2;
                                    long j20 = j17;
                                    int max5 = (int) Math.max(0L, Math.min(j19, ((max4 - 1500) - j17) << 4));
                                    final long j21 = j20 + (max5 / 16);
                                    boolean z2 = z;
                                    final long[] jArr = new long[1];
                                    Long l4 = l2;
                                    jArr[0] = l4 != null ? l4.longValue() : j152 + 2000;
                                    final long[] jArr2 = {Long.MAX_VALUE};
                                    if (!z2) {
                                        final int i14 = i9;
                                        StringBuilder p = os2.p("Dictation: captions: chunk ", i112, ", initial ", i13, " ms ready in ");
                                        p.append(SystemClock.elapsedRealtime() - j10);
                                        p.append(" ms (streaming rest)");
                                        qe4.b(p.toString());
                                        final hab habVar = new hab(fabVar3, Arrays.copyOfRange(fArr2, max5, i12), j21, max4, j152, l4, j9, jArr, jArr2, atomicBoolean2);
                                        final AtomicBoolean atomicBoolean4 = atomicBoolean2;
                                        pm.h3(new Runnable() { // from class: dab
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                qab qabVar2 = qab.this;
                                                boolean z3 = qabVar2.i;
                                                hab habVar2 = habVar;
                                                if (!z3) {
                                                    int i15 = qabVar2.h;
                                                    int i16 = i14;
                                                    if (i16 == i15) {
                                                        qabVar2.j(i112, null, habVar2, max4, jArr, jArr2, j21, atomicBoolean4, i16);
                                                        return;
                                                    }
                                                }
                                                habVar2.close();
                                            }
                                        });
                                        return;
                                    }
                                    fabVar3.close();
                                    if (j18 < j9 - 1000) {
                                        jArr2[0] = j18;
                                    }
                                    long j22 = jArr2[0];
                                    if (j22 > j152 + 2000) {
                                        if (l4 == null) {
                                            j11 = j21;
                                            j22 = j20 + (qab.s(((int) ((j152 - 2000) - j20)) << 4, Math.min(i12, ((int) (r21 - j20)) << 4), fArr2) / 16);
                                            long max6 = Math.max(max4, Math.min(j18, j22));
                                            jArr[0] = max6;
                                            float[] copyOfRange = max6 - max4 < 100 ? Arrays.copyOfRange(fArr2, max5, (int) Math.max(max5, Math.min(j19, ((max6 + 1500) - j20) << 4))) : null;
                                            StringBuilder p2 = os2.p("Dictation: captions: chunk ", i112, ", ", i13, " ms decoded (short) in ");
                                            p2.append(SystemClock.elapsedRealtime() - j10);
                                            p2.append(" ms");
                                            qe4.b(p2.toString());
                                            final float[] fArr3 = copyOfRange;
                                            final long j23 = j11;
                                            final int i15 = i9;
                                            pm.h3(new Runnable() { // from class: cab
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    qab qabVar2 = qab.this;
                                                    if (qabVar2.i) {
                                                        return;
                                                    }
                                                    int i16 = qabVar2.h;
                                                    int i17 = i15;
                                                    if (i17 == i16) {
                                                        qabVar2.j(i112, fArr3, null, max4, jArr, jArr2, j23, null, i17);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        j22 = l4.longValue();
                                    }
                                    j11 = j21;
                                    long max62 = Math.max(max4, Math.min(j18, j22));
                                    jArr[0] = max62;
                                    if (max62 - max4 < 100) {
                                    }
                                    StringBuilder p22 = os2.p("Dictation: captions: chunk ", i112, ", ", i13, " ms decoded (short) in ");
                                    p22.append(SystemClock.elapsedRealtime() - j10);
                                    p22.append(" ms");
                                    qe4.b(p22.toString());
                                    final float[] fArr32 = copyOfRange;
                                    final long j232 = j11;
                                    final int i152 = i9;
                                    pm.h3(new Runnable() { // from class: cab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            qab qabVar2 = qab.this;
                                            if (qabVar2.i) {
                                                return;
                                            }
                                            int i16 = qabVar2.h;
                                            int i17 = i152;
                                            if (i17 == i16) {
                                                qabVar2.j(i112, fArr32, null, max4, jArr, jArr2, j232, null, i17);
                                            }
                                        }
                                    });
                                    return;
                                }
                                fabVar.close();
                            }
                            pm.h3(new qb7(qabVar, i102, atomicBoolean2.get(), i112, j142, j152, j12));
                        }
                    }, "StoryCaptions").start();
                    return;
                }
                float[] fArr2 = iabVar.a;
                long j9 = iabVar.b;
                long j10 = iabVar.c;
                if (fArr2 != null) {
                    long j11 = iabVar.d;
                    i2 = i;
                    long length = (fArr2.length / 16) + j11;
                    long j12 = length < j10 - 1000 ? length : Long.MAX_VALUE;
                    if (i2 == 0) {
                        j = j9;
                        j4 = j12;
                        s = j11;
                    } else if (l != null) {
                        j = j9;
                        j4 = j12;
                        s = l.longValue();
                    } else {
                        j4 = j12;
                        i4 = 4;
                        j = j9;
                        s = j11 + (s(((int) ((j6 - 2000) - j11)) << 4, ((int) ((2000 + j6) - j11)) << 4, fArr2) / 16);
                        long longValue = j4 > 32000 + j6 ? j4 : l2 != null ? l2.longValue() : (s(((int) ((j6 + 28000) - j11)) << i4, ((int) (r4 - j11)) << i4, fArr2) / 16) + j11;
                        j6 = Math.max(j11, Math.min(length, s));
                        long max3 = Math.max(j6, Math.min(length, longValue));
                        int max4 = (int) Math.max(0L, Math.min(fArr2.length, ((j6 - 1500) - j11) << i4));
                        j2 = (max4 / 16) + j11;
                        float[] copyOfRange = max3 - j6 >= 100 ? Arrays.copyOfRange(fArr2, max4, (int) Math.max(max4, Math.min(fArr2.length, ((1500 + max3) - j11) << i4))) : null;
                        j7 = max3;
                        fArr = copyOfRange;
                        j3 = j4;
                        i3 = 1;
                    }
                    i4 = 4;
                    if (j4 > 32000 + j6) {
                    }
                    j6 = Math.max(j11, Math.min(length, s));
                    long max32 = Math.max(j6, Math.min(length, longValue));
                    int max42 = (int) Math.max(0L, Math.min(fArr2.length, ((j6 - 1500) - j11) << i4));
                    j2 = (max42 / 16) + j11;
                    if (max32 - j6 >= 100) {
                    }
                    j7 = max32;
                    fArr = copyOfRange;
                    j3 = j4;
                    i3 = 1;
                } else {
                    i2 = i;
                    j = j9;
                    j2 = j6;
                    fArr = null;
                    i3 = 1;
                    j3 = Long.MAX_VALUE;
                }
                long[] jArr = new long[i3];
                jArr[0] = j7;
                if (fArr2 == null) {
                    j3 = j;
                }
                long[] jArr2 = new long[i3];
                jArr2[0] = j3;
                j(i2, fArr, null, j6, jArr, jArr2, j2, null, i7);
                return;
            }
        }
        c = c(j5 - 1);
        lab labVar2 = this.y;
        c2 = c(labVar2 == null ? labVar2.get() : this.w);
        if (n(c2)) {
        }
        if (i >= 0) {
        }
    }

    public final void r() {
        String C;
        if (this.L == null || this.Q || this.i || this.f == null || !this.s || (C = C()) == null) {
            return;
        }
        TreeMap D = D(this.L);
        lab labVar = this.y;
        int c = c(labVar != null ? labVar.get() : this.w);
        int i = this.d;
        int i2 = i >= 0 ? i + c : ConnectionsManager.DEFAULT_DATACENTER_ID;
        ArrayList arrayList = new ArrayList();
        Integer valueOf = Integer.valueOf(c);
        TreeMap treeMap = this.t;
        for (Integer num : treeMap.tailMap(valueOf, true).keySet()) {
            if (num.intValue() > i2) {
                break;
            } else {
                arrayList.add(num);
            }
        }
        if (this.d < 0) {
            arrayList.addAll(treeMap.headMap(Integer.valueOf(c), false).keySet());
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            Integer num2 = (Integer) obj;
            int intValue = num2.intValue();
            gab gabVar = (gab) treeMap.get(num2);
            if (gabVar != null && gabVar.a != null && gabVar.b != null) {
                pab pabVar = (pab) D.get(num2);
                if (pabVar == null) {
                    pabVar = new pab();
                    D.put(num2, pabVar);
                } else if (pabVar.d) {
                    continue;
                }
                ArrayList v = v(gabVar);
                for (int i4 = 0; i4 < v.size() && (gabVar.c || i4 != v.size() - 1); i4++) {
                    String u = u(gabVar, (int[]) v.get(i4));
                    if (!pabVar.a.containsKey(u)) {
                        int[] iArr = (int[]) v.get(i4);
                        String str = gabVar.a;
                        int[] iArr2 = gabVar.b;
                        String substring = str.substring(iArr2[iArr[0] << 2], iArr2[(iArr[1] << 2) + 1]);
                        this.Q = true;
                        int i5 = this.P + 1;
                        this.P = i5;
                        String str2 = this.L;
                        this.O = LocalTranslate.l(C, str2, ye6.n(substring, null, null), this.M, new eab(this, i5, substring, pabVar, u, intValue, str2));
                        return;
                    }
                }
                if (gabVar.c) {
                    b(intValue, gabVar, pabVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0217 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0246 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() {
        boolean z;
        int i;
        long j;
        mab mabVar;
        String str;
        int i2;
        int i3;
        ArrayList arrayList;
        int i4;
        int i5;
        float f;
        float f2;
        int i6;
        int i7;
        float f3;
        char charAt;
        boolean z2;
        long j2;
        int i8;
        int i9;
        int[] iArr;
        int i10;
        float f4;
        int[] iArr2;
        String str2;
        ArrayList arrayList2 = new ArrayList();
        String str3 = this.L;
        TreeMap treeMap = str3 != null ? (TreeMap) this.N.get(str3) : null;
        String str4 = this.L;
        TreeMap treeMap2 = this.t;
        if (str4 != null) {
            TreeSet treeSet = new TreeSet(treeMap2.keySet());
            if (treeMap != null) {
                treeSet.addAll(treeMap.keySet());
            }
            Iterator it = treeSet.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                num.getClass();
                pab pabVar = treeMap != null ? (pab) treeMap.get(num) : null;
                if (pabVar != null && (str2 = pabVar.b) != null) {
                    gab gabVar = new gab();
                    gabVar.a = str2;
                    gabVar.b = pabVar.c;
                    arrayList2.add(gabVar);
                }
            }
        } else {
            arrayList2.addAll(treeMap2.values());
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList2.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList2.get(i12);
            i12++;
            int[] iArr3 = ((gab) obj).b;
            if (iArr3 != null) {
                i11 += iArr3.length;
            }
        }
        int[] iArr4 = new int[i11];
        int size2 = arrayList2.size();
        int i13 = 0;
        int i14 = 0;
        while (i14 < size2) {
            Object obj2 = arrayList2.get(i14);
            i14++;
            gab gabVar2 = (gab) obj2;
            if (gabVar2.a != null && (iArr2 = gabVar2.b) != null && iArr2.length != 0) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                int length = sb.length();
                sb.append(gabVar2.a);
                int i15 = 0;
                while (true) {
                    int i16 = i15 + 3;
                    int[] iArr5 = gabVar2.b;
                    if (i16 < iArr5.length) {
                        iArr4[i13] = length + iArr5[i15];
                        iArr4[i13 + 1] = length + iArr5[i15 + 1];
                        int i17 = i13 + 3;
                        iArr4[i13 + 2] = iArr5[i15 + 2];
                        i13 += 4;
                        iArr4[i17] = iArr5[i16];
                        i15 += 4;
                    }
                }
            }
        }
        String sb2 = sb.toString();
        if (i13 != i11) {
            iArr4 = Arrays.copyOf(iArr4, i13);
        }
        fd1 fd1Var = this.F;
        int i18 = this.H;
        float f5 = this.G;
        int i19 = 1;
        if (i18 > 1) {
            f5 = f5 * i18 * 0.9f;
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList3 = this.D;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        arrayList3.clear();
        int length2 = iArr4.length / 4;
        if (length2 != 0) {
            float f6 = 0.0f;
            if (fd1Var == null || f5 <= 0.0f) {
                f5 = 36.0f;
            }
            float[] fArr = new float[length2 + 1];
            float[] fArr2 = new float[length2];
            int i20 = 0;
            while (i20 < length2) {
                int i21 = i20 << 2;
                int i22 = iArr4[i21];
                int i23 = iArr4[i21 + 1];
                if (i20 > 0) {
                    f4 = f6;
                    int i24 = iArr4[i21 - 3];
                    fArr2[i20] = i24 >= i22 ? f4 : fd1Var != null ? fd1Var.b(sb2.subSequence(i24, i22)) : i22 - i24;
                } else {
                    f4 = f6;
                }
                int i25 = i20 + 1;
                fArr[i25] = fArr[i20] + fArr2[i20] + (fd1Var != null ? fd1Var.b(sb2.subSequence(i22, i23)) : i23 - i22);
                i20 = i25;
                f6 = f4;
            }
            float f7 = f6;
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (true) {
                j = 700;
                if (i >= length2) {
                    break;
                }
                if (i != length2 - 1 && l(iArr4, i) <= 700) {
                    int i27 = i << 2;
                    i = h(sb2.subSequence(iArr4[i27], iArr4[i27 + 1])) ? 0 : i + 1;
                }
                arrayList5.add(new int[]{i26, i});
                i26 = i + 1;
            }
            int i28 = 0;
            while (i28 < arrayList5.size()) {
                int[] iArr6 = (int[]) arrayList5.get(i28);
                if (iArr6[i19] - iArr6[0] > i19) {
                    j2 = j;
                    i8 = i19;
                } else {
                    int[] iArr7 = i28 > 0 ? (int[]) arrayList5.get(i28 - 1) : null;
                    int i29 = i28 + 1;
                    j2 = j;
                    int[] iArr8 = i29 < arrayList5.size() ? (int[]) arrayList5.get(i29) : null;
                    if (iArr7 == null || l(iArr4, iArr7[i19]) > j2) {
                        i8 = i19;
                    } else {
                        i8 = i19;
                        if (E(fArr, fArr2, iArr7[0], iArr6[i8]) <= f5) {
                            i9 = i8;
                            if (iArr8 != null || l(iArr4, iArr6[i8]) > j2) {
                                iArr = iArr6;
                            } else {
                                iArr = iArr6;
                                if (E(fArr, fArr2, iArr6[0], iArr8[i8]) <= f5) {
                                    i10 = i8;
                                    if (i9 == 0 && (i10 == 0 || l(iArr4, iArr7[i8]) <= l(iArr4, iArr[i8]))) {
                                        iArr7[i8] = iArr[i8];
                                        arrayList5.remove(i28);
                                        i28 = Math.max(-1, i28 - 2);
                                    } else if (i10 != 0) {
                                        iArr8[0] = iArr[0];
                                        arrayList5.remove(i28);
                                        i28 = Math.max(-1, i28 - 1);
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
                    if (iArr8 != null) {
                    }
                    iArr = iArr6;
                    i10 = 0;
                    if (i9 == 0) {
                    }
                    if (i10 != 0) {
                    }
                }
                i28++;
                i19 = i8;
                j = j2;
            }
            long j3 = j;
            int i30 = i19;
            int i31 = 0;
            while (z) {
                int i32 = i31 + 1;
                if (i32 >= arrayList5.size()) {
                    break;
                }
                int[] iArr9 = (int[]) arrayList5.get(i31);
                int[] iArr10 = (int[]) arrayList5.get(i32);
                if (l(iArr4, iArr9[i30]) > j3 || E(fArr, fArr2, iArr9[0], iArr10[i30]) > f5) {
                    z2 = z;
                } else {
                    int i33 = iArr10[i30];
                    z2 = z;
                    if (iArr4[(i33 << 2) + 3] - iArr4[(iArr9[0] << 2) + 2] <= 7000) {
                        iArr9[i30] = i33;
                        arrayList5.remove(i32);
                        z = z2;
                    }
                }
                i31 = i32;
                z = z2;
            }
            int i34 = 2;
            ArrayList arrayList6 = new ArrayList();
            int size3 = arrayList5.size();
            int i35 = 0;
            while (i35 < size3) {
                Object obj3 = arrayList5.get(i35);
                int i36 = i35 + 1;
                int[] iArr11 = (int[]) obj3;
                int i37 = iArr11[0];
                int i38 = iArr11[i30];
                if (i37 == i38 || E(fArr, fArr2, i37, i38) <= f5) {
                    arrayList = arrayList5;
                    i4 = size3;
                    i5 = i36;
                    arrayList6.add(iArr11);
                } else {
                    int i39 = iArr11[0];
                    int i40 = iArr11[i30];
                    int i41 = i40 - i39;
                    int i42 = i41 + 1;
                    float E = E(fArr, fArr2, i39, i40);
                    int i43 = i41 + 2;
                    arrayList = arrayList5;
                    float[] fArr3 = new float[i43];
                    int i44 = i30;
                    while (i44 < i42) {
                        int i45 = i44;
                        int i46 = ((i39 + i44) - 1) << 2;
                        int i47 = size3;
                        int i48 = i36;
                        CharSequence subSequence = sb2.subSequence(iArr4[i46], iArr4[i46 + 1]);
                        if (subSequence.length() != 0 && ((charAt = subSequence.charAt(subSequence.length() - 1)) == ',' || charAt == ';' || charAt == ':' || charAt == 8212 || charAt == 8211 || charAt == 1548 || charAt == 12289 || charAt == 65292)) {
                            fArr3[i45] = fArr3[i45] - 0.3f;
                        }
                        fArr3[i45] = fArr3[i45] - ((Math.min(500L, Math.max(0L, l(iArr4, r2))) * 0.3f) / 500.0f);
                        i44 = i45 + 1;
                        size3 = i47;
                        i36 = i48;
                        i39 = i39;
                        i43 = i43;
                    }
                    i4 = size3;
                    i5 = i36;
                    int i49 = i39;
                    int i50 = i43;
                    int i51 = i34;
                    int max = Math.max(i51, (int) Math.ceil(E / f5));
                    while (true) {
                        if (max <= i42) {
                            float f8 = E / max;
                            int i52 = max + 1;
                            int[] iArr12 = new int[i51];
                            iArr12[i30] = i50;
                            iArr12[0] = i52;
                            float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, iArr12);
                            int[] iArr13 = new int[2];
                            iArr13[i30] = i50;
                            iArr13[0] = i52;
                            int[][] iArr14 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr13);
                            int length3 = fArr4.length;
                            int i53 = 0;
                            while (true) {
                                f = Float.MAX_VALUE;
                                if (i53 >= length3) {
                                    break;
                                }
                                int i54 = i53;
                                Arrays.fill(fArr4[i54], Float.MAX_VALUE);
                                i53 = i54 + 1;
                            }
                            fArr4[0][0] = f7;
                            int i55 = i30;
                            while (i55 <= max) {
                                int i56 = i55;
                                while (true) {
                                    f2 = f;
                                    if (i56 <= i42 - (max - i55)) {
                                        int i57 = i55 - 1;
                                        int i58 = i55;
                                        int i59 = i57;
                                        while (i59 < i56) {
                                            if (fArr4[i57][i59] == f2) {
                                                i6 = i59;
                                                i7 = i57;
                                            } else {
                                                i6 = i59;
                                                i7 = i57;
                                                float E2 = E(fArr, fArr2, i49 + i6, (i49 + i56) - 1);
                                                if (E2 > f5) {
                                                    f3 = E2;
                                                    if (i56 - i6 > i30) {
                                                    }
                                                } else {
                                                    f3 = E2;
                                                }
                                                float f9 = (f3 - f8) / f5;
                                                float f10 = (f9 * f9) + fArr4[i7][i6] + fArr3[i56];
                                                float f11 = (i56 - i6 != 1 || i42 <= max) ? f10 : f10 + 1.0f;
                                                float[] fArr5 = fArr4[i58];
                                                if (f11 < fArr5[i56]) {
                                                    fArr5[i56] = f11;
                                                    iArr14[i58][i56] = i6;
                                                }
                                            }
                                            i59 = i6 + 1;
                                            i57 = i7;
                                            i30 = 1;
                                        }
                                        i56++;
                                        i55 = i58;
                                        f = f2;
                                        i30 = 1;
                                    }
                                }
                                i55++;
                                f = f2;
                                i30 = 1;
                            }
                            if (fArr4[max][i42] == f) {
                                max = i52;
                                i51 = 2;
                                i30 = 1;
                            } else {
                                int size4 = arrayList6.size();
                                while (max >= 1) {
                                    int i60 = iArr14[max][i42];
                                    arrayList6.add(size4, new int[]{i49 + i60, (i49 + i42) - 1});
                                    max--;
                                    i42 = i60;
                                }
                            }
                        } else {
                            for (int i61 = i49; i61 <= i40; i61++) {
                                arrayList6.add(new int[]{i61, i61});
                            }
                        }
                    }
                }
                arrayList5 = arrayList;
                size3 = i4;
                i35 = i5;
                i30 = 1;
                i34 = 2;
            }
            int i62 = 0;
            while (i62 < arrayList6.size()) {
                int[] iArr15 = (int[]) arrayList6.get(i62);
                if (iArr15[0] == iArr15[1]) {
                    int[] iArr16 = i62 > 0 ? (int[]) arrayList6.get(i62 - 1) : null;
                    int i63 = i62 + 1;
                    int[] iArr17 = i63 < arrayList6.size() ? (int[]) arrayList6.get(i63) : null;
                    boolean z3 = iArr16 != null && l(iArr4, iArr16[1]) <= j3 && E(fArr, fArr2, iArr16[0], iArr15[1]) <= f5;
                    boolean z4 = iArr17 != null && l(iArr4, iArr15[1]) <= j3 && E(fArr, fArr2, iArr15[0], iArr17[1]) <= f5;
                    if (z3 && (!z4 || l(iArr4, iArr16[1]) <= l(iArr4, iArr15[1]))) {
                        iArr16[1] = iArr15[1];
                        i3 = i62 - 1;
                        arrayList6.remove(i62);
                    } else if (z4) {
                        iArr17[0] = iArr15[0];
                        i3 = i62 - 1;
                        arrayList6.remove(i62);
                    }
                    i62 = i3;
                }
                i62++;
            }
            char c = 1;
            int size5 = arrayList6.size();
            int i64 = 0;
            while (i64 < size5) {
                Object obj4 = arrayList6.get(i64);
                i64++;
                int[] iArr18 = (int[]) obj4;
                int i65 = iArr18[0];
                int i66 = iArr18[c];
                int i67 = i65 << 2;
                long j4 = iArr4[i67 + 2];
                int i68 = 0;
                while (true) {
                    if (i68 >= arrayList4.size()) {
                        mabVar = null;
                        break;
                    } else {
                        if (((mab) arrayList4.get(i68)).a == j4) {
                            mabVar = (mab) arrayList4.get(i68);
                            break;
                        }
                        i68++;
                    }
                }
                if (mabVar == null) {
                    mabVar = new mab();
                    mabVar.a = j4;
                }
                int i69 = i66 << 2;
                mabVar.b = iArr4[i69 + 3] + 300;
                if (mabVar.e) {
                    str = sb2;
                    i2 = size5;
                    c = 1;
                } else {
                    String substring = sb2.substring(iArr4[i67], iArr4[i69 + 1]);
                    CharSequence charSequence = mabVar.c;
                    if (charSequence == null || !substring.contentEquals(charSequence)) {
                        mabVar.c = substring;
                    }
                    c = 1;
                    int[] iArr19 = new int[((i66 - i65) + 1) << 2];
                    int i70 = i65;
                    while (i70 <= i66) {
                        int i71 = (i70 - i65) << 2;
                        int i72 = i70 << 2;
                        iArr19[i71] = iArr4[i72] - iArr4[i67];
                        iArr19[i71 + 1] = iArr4[i72 + 1] - iArr4[i67];
                        iArr19[i71 + 2] = iArr4[i72 + 2];
                        iArr19[i71 + 3] = iArr4[i72 + 3];
                        i70++;
                        size5 = size5;
                        sb2 = sb2;
                    }
                    str = sb2;
                    i2 = size5;
                    mabVar.d = iArr19;
                }
                arrayList3.add(mabVar);
                size5 = i2;
                sb2 = str;
            }
            int i73 = 0;
            while (true) {
                int i74 = i73 + 1;
                if (i74 >= arrayList3.size()) {
                    break;
                }
                ((mab) arrayList3.get(i73)).b = Math.max(((mab) arrayList3.get(i73)).a, Math.min(((mab) arrayList3.get(i73)).b, ((mab) arrayList3.get(i74)).a));
                i73 = i74;
            }
        }
        kab kabVar = this.E;
        if (kabVar != null) {
            kabVar.m(arrayList3);
        }
    }

    public final void w(fd1 fd1Var, float f, int i) {
        boolean z = (this.F == null || (f == this.G && i == this.H)) ? false : true;
        this.F = fd1Var;
        this.G = f;
        this.H = Math.max(1, i);
        if (!z || this.t.isEmpty()) {
            return;
        }
        t();
    }

    public final void x(cof cofVar) {
        this.q = cofVar;
        this.s = false;
        qbf qbfVar = new qbf((Object) this, (Object) cofVar, SystemClock.elapsedRealtime(), (byte) 9);
        wi7 wi7Var = cofVar.a;
        wi7Var.a.b(new tc2(wi7Var, cofVar.b, cofVar.c, cofVar.d, qbfVar));
    }

    public final void y(String str, boolean z) {
        String i = LocalTranslate.i(str);
        String C = C();
        if (i != null && (C == null || i.equals(C) || !cf6.b(cf6.o(C, i)))) {
            i = null;
        }
        this.M = z;
        if (TextUtils.equals(i, this.L)) {
            return;
        }
        this.P++;
        this.Q = false;
        zv5 zv5Var = this.O;
        if (zv5Var != null) {
            zv5Var.run();
            this.O = null;
        }
        this.L = i;
        qe4.b("Dictation: captions: ".concat(i != null ? zo6.p("translated ", C, " → ", i) : "as heard"));
        if (this.f != null) {
            t();
        }
        r();
    }

    public final void z(long j, long j2, kab kabVar) {
        this.E = kabVar;
        if (this.f != null) {
            this.w = j;
            this.x = j2;
            this.z = true;
            this.C = false;
            ArrayList arrayList = this.D;
            if (!arrayList.isEmpty()) {
                kabVar.m(arrayList);
            }
            q();
            r();
        }
    }

    public qab(File file, long j, long j2, ct0 ct0Var) {
        byte b = 11;
        xc9 xc9Var = new xc9(file.getAbsolutePath(), file, b);
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.l = new HashMap();
        this.m = -1;
        this.p = new AtomicBoolean();
        this.s = true;
        this.t = new TreeMap();
        this.u = new HashMap();
        this.v = Long.MAX_VALUE;
        this.D = new ArrayList();
        this.H = 1;
        this.K = new o6a(this, b);
        this.N = new HashMap();
        this.j = false;
        this.c = xc9Var;
        this.e = ct0Var;
        this.w = j;
        this.x = j2;
        String str = xc9Var.n() + "|" + j;
        this.b = str;
        if (str.equals(T)) {
            this.f = U;
        } else {
            new Thread(new k50((Object) this, j, j2, (Object) xc9Var, (byte) 17), "StoryCaptions").start();
        }
    }
}
