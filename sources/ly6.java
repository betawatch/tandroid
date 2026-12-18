// default package

import android.util.LongSparseArray;
import android.util.SparseArray;
import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ly6 implements pe4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public hy6 A;
    public ky6 B;
    public boolean C;
    public int D;
    public long E;
    public final SparseArray F;
    public boolean G;
    public long H;
    public int I;
    public long J;
    public long K;
    public int L;
    public boolean M;
    public long N;
    public long O;
    public long P;
    public boolean Q;
    public long R;
    public boolean S;
    public long T;
    public boolean U;
    public byte V;
    public long W;
    public long X;
    public int Y;
    public int Z;
    public final jf3 a;
    public int[] a0;
    public final lwc b;
    public int b0;
    public final SparseArray c;
    public int c0;
    public final LongSparseArray d;
    public int d0;
    public final boolean e;
    public int e0;
    public final boolean f;
    public boolean f0;
    public final boolean g;
    public long g0;
    public final wwb h;
    public int h0;
    public final jd8 i;
    public int i0;
    public final jd8 j;
    public int j0;
    public final jd8 k;
    public boolean k0;
    public final jd8 l;
    public boolean l0;
    public final jd8 m;
    public boolean m0;
    public final jd8 n;
    public short n0;
    public final jd8 o;
    public byte o0;
    public final jd8 p;
    public boolean p0;
    public final jd8 q;
    public re4 q0;
    public final jd8 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = ovc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        fr1.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        fr1.p(v18.J2, hashMap, "htc_video_rotA-180", v18.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public ly6(wwb wwbVar, int i) {
        jf3 jf3Var = new jf3();
        this.u = -1L;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        this.L = -1;
        this.N = -1L;
        this.O = -1L;
        this.P = -1L;
        this.R = -1L;
        this.T = -9223372036854775807L;
        this.a = jf3Var;
        jf3Var.d = new ah3(this);
        this.h = wwbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new lwc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new jd8(4);
        this.l = new jd8(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new jd8(4);
        this.i = new jd8(h1e.c);
        this.j = new jd8(4);
        this.n = new jd8();
        this.o = new jd8();
        this.p = new jd8(8);
        this.q = new jd8();
        this.r = new jd8();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        nif.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = ovc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // pe4
    public final int b(qe4 qe4Var, w31 w31Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            tf3 tf3Var = (tf3) qe4Var;
            boolean a = this.a.a(tf3Var);
            if (a) {
                long j = tf3Var.d;
                if (this.Q) {
                    this.R = j;
                    w31Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        w31Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((tf3) qe4Var).d;
                if (this.M) {
                    this.O = j3;
                    w31Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        w31Var.a = j4;
                        this.O = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            }
            z = a;
        }
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return -1;
            }
            ky6 ky6Var = (ky6) sparseArray.valueAt(i);
            ky6Var.d0.getClass();
            hpc hpcVar = ky6Var.W;
            if (hpcVar != null) {
                hpcVar.a(ky6Var.d0, ky6Var.l);
            }
            i++;
        }
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        rd rdVar = new rd((byte) 14);
        jd8 jd8Var = (jd8) rdVar.c;
        tf3 tf3Var = (tf3) qe4Var;
        long j = tf3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        tf3Var.l(jd8Var.a, 0, 4, false);
        long C = jd8Var.C();
        rdVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = rdVar.b + 1;
                rdVar.b = i2;
                if (i2 == i) {
                    break;
                }
                tf3Var.l(jd8Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (jd8Var.a[0] & 255);
            } else {
                long v02 = rdVar.v0(tf3Var);
                long j3 = rdVar.b;
                if (v02 != Long.MIN_VALUE && (j == -1 || j3 + v02 < j)) {
                    while (true) {
                        long j4 = rdVar.b;
                        long j5 = j3 + v02;
                        if (j4 < j5) {
                            if (rdVar.v0(tf3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long v03 = rdVar.v0(tf3Var);
                            if (v03 < 0 || v03 > 2147483647L) {
                                break;
                            }
                            if (v03 != 0) {
                                int i3 = (int) v03;
                                tf3Var.a(i3, false);
                                rdVar.b += i3;
                            }
                        } else if (j4 == j5) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // pe4
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        jf3 jf3Var = this.a;
        jf3Var.e = (byte) 0;
        jf3Var.b.clear();
        lwc lwcVar = jf3Var.c;
        lwcVar.a = false;
        lwcVar.b = 0;
        lwc lwcVar2 = this.b;
        lwcVar2.a = false;
        lwcVar2.b = 0;
        o();
        this.G = false;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        if (!this.C) {
            this.F.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return;
            }
            hpc hpcVar = ((ky6) sparseArray.valueAt(i)).W;
            if (hpcVar != null) {
                hpcVar.b = false;
                hpcVar.c = 0;
            }
            i++;
        }
    }

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        if (this.g) {
            re4Var = new pp4(re4Var, this.h);
        }
        this.q0 = re4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw md8.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw md8.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(ky6 ky6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        hpc hpcVar = ky6Var.W;
        if (hpcVar != null) {
            hpcVar.b(ky6Var.d0, j, i, i2, i3, ky6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(ky6Var.c) || "S_TEXT/ASS".equals(ky6Var.c) || "S_TEXT/SSA".equals(ky6Var.c) || "S_TEXT/WEBVTT".equals(ky6Var.c)) {
                if (this.Z > 1) {
                    v0e.g("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        v0e.g("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = ky6Var.c;
                        jd8 jd8Var = this.o;
                        byte[] bArr = jd8Var.a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                            case "S_TEXT/SSA":
                                j2 = j(j3, 10000L, "%01d:%02d:%02d:%02d");
                                i4 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                j2 = j(j3, 1000L, "%02d:%02d:%02d.%03d");
                                i4 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                j2 = j(j3, 1000L, "%02d:%02d:%02d,%03d");
                                i4 = 19;
                                break;
                            default:
                                ce8.d();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = jd8Var.b;
                        while (true) {
                            if (i6 < jd8Var.c) {
                                if (jd8Var.a[i6] == 0) {
                                    jd8Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        ky6Var.d0.e(jd8Var.c, jd8Var);
                        i5 = i2 + jd8Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            jd8 jd8Var2 = this.r;
                            if (i7 > 1) {
                                jd8Var2.K(0);
                            } else {
                                int i8 = jd8Var2.c;
                                ky6Var.d0.b(jd8Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        ky6Var.d0.a(j, i, i5, i3, ky6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            ky6Var.d0.a(j, i, i5, i3, ky6Var.l);
        }
        this.U = true;
    }

    public final hy6 k(int i) {
        hy6 hy6Var = this.A;
        if (hy6Var != null) {
            return hy6Var;
        }
        throw md8.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (!this.z) {
            return;
        }
        if (this.P != -1 && !this.S) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                re4 re4Var = this.q0;
                re4Var.getClass();
                re4Var.E0();
                this.z = false;
                return;
            }
            if (((ky6) sparseArray.valueAt(i)).X) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m() {
        if (this.C) {
            return;
        }
        if (this.e && this.N != -1) {
            this.M = true;
            return;
        }
        re4 re4Var = this.q0;
        re4Var.getClass();
        re4Var.S1(new ke0(this.x));
        this.C = true;
    }

    public final void n(tf3 tf3Var, int i) {
        jd8 jd8Var = this.k;
        if (jd8Var.c >= i) {
            return;
        }
        byte[] bArr = jd8Var.a;
        if (bArr.length < i) {
            jd8Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = jd8Var.a;
        int i2 = jd8Var.c;
        tf3Var.f(bArr2, i2, i - i2, false);
        jd8Var.M(i);
    }

    public final void o() {
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = (short) 0;
        this.o0 = (byte) 0;
        this.p0 = false;
        this.n.K(0);
    }

    public final long p(long j) {
        long j2 = this.v;
        if (j2 == -9223372036854775807L) {
            throw md8.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = ovc.a;
        return ovc.g0(j, j2, 1000L, RoundingMode.DOWN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r29v10 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(ky6 ky6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        es7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!ky6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    hy6 hy6Var = (hy6) longSparseArray.valueAt(i2);
                    long j7 = hy6Var.e;
                    if (j7 == 0 || j7 == ky6Var.e) {
                        long j8 = hy6Var.b;
                        String str = ovc.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = hy6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new bm1(j9, j10, hy6Var.d, hy6Var.f != null ? new sa6(hy6Var.g, hy6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    ew4 ew4Var = ky6Var.e0;
                    ew4Var.getClass();
                    dw4 a2 = ew4Var.a();
                    es7 es7Var = ky6Var.e0.m;
                    a2.l = es7Var != null ? es7Var.a((cs7[]) arrayList.toArray(new zl1[0])) : new es7(arrayList);
                    ky6Var.e0 = new ew4(a2);
                    ky6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (ky6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(ky6Var.d);
        if (ky6Var.Z || list == null || list.isEmpty()) {
            return;
        }
        if (list.isEmpty()) {
            j = -9223372036854775807L;
            z3 = false;
        } else {
            int min = Math.min(list.size(), 20);
            double d = 0.0d;
            j = -9223372036854775807L;
            int i3 = 0;
            int i4 = -1;
            while (true) {
                if (i3 >= min) {
                    z = z4;
                    break;
                }
                long j14 = j6;
                iy6 iy6Var = (iy6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = iy6Var.a;
                z = z5;
                int i5 = i;
                long j17 = iy6Var.c;
                long j18 = j12;
                long j19 = iy6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    iy6 iy6Var2 = (iy6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (iy6Var2.b + iy6Var2.c) - (j19 + j17);
                    j5 = iy6Var2.a - j16;
                } else {
                    j3 = j13;
                    j4 = (j18 + j3) - (j19 + j17);
                    j5 = j15 - j16;
                }
                if (j5 > j14) {
                    double d2 = j4 / j5;
                    if (d2 > d) {
                        i4 = i3;
                        d = d2;
                    }
                }
                i3++;
                z4 = z ? 1 : 0;
                j6 = j14;
                j11 = j15;
                j12 = j18;
                j13 = j3;
                i = 1;
            }
            z3 = z;
            if (i4 != -1) {
                j2 = ((iy6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    ew4 ew4Var2 = ky6Var.e0;
                    ew4Var2.getClass();
                    es7 es7Var2 = ew4Var2.m;
                    bac bacVar = new bac(j2);
                    if (es7Var2 == null) {
                        z2 = true;
                        cs7[] cs7VarArr = new cs7[1];
                        cs7VarArr[r29] = bacVar;
                        a = new es7(cs7VarArr);
                    } else {
                        z2 = true;
                        cs7[] cs7VarArr2 = new cs7[1];
                        cs7VarArr2[r29] = bacVar;
                        a = es7Var2.a(cs7VarArr2);
                    }
                    dw4 a3 = ky6Var.e0.a();
                    a3.l = a;
                    ky6Var.e0 = new ew4(a3);
                    ky6Var.Z = z2;
                    return;
                }
                return;
            }
        }
        j2 = j;
        r29 = z3;
        if (j2 == j) {
        }
    }

    /* JADX WARN: Type inference failed for: r6v64, types: [int, short] */
    public final int r(tf3 tf3Var, ky6 ky6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(ky6Var.c)) {
            s(tf3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(ky6Var.c) || "S_TEXT/SSA".equals(ky6Var.c)) {
            s(tf3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(ky6Var.c)) {
            s(tf3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (ky6Var.X) {
            ky6Var.e0.getClass();
            ew4 j = oqc.j(tf3Var, i, ky6Var.e0);
            ky6Var.e0 = j;
            ky6Var.d0.g(j);
            ky6Var.X = false;
            l();
        }
        rkc rkcVar = ky6Var.d0;
        boolean z2 = this.k0;
        jd8 jd8Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = ky6Var.j;
            jd8 jd8Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    tf3Var.f(jd8Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = jd8Var2.a[0];
                    if ((b & 128) == 128) {
                        throw md8.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        jd8 jd8Var3 = this.p;
                        tf3Var.f(jd8Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        jd8Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        jd8Var2.N(0);
                        rkcVar.b(jd8Var2, 1, 1);
                        this.i0++;
                        jd8Var3.N(0);
                        rkcVar.b(jd8Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            tf3Var.f(jd8Var2.a, 0, 1, false);
                            this.h0++;
                            jd8Var2.N(0);
                            this.n0 = jd8Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        jd8Var2.K(i7);
                        tf3Var.f(jd8Var2.a, 0, i7, false);
                        this.h0 += i7;
                        short s2 = (short) ((this.n0 / 2) + 1);
                        int i8 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.s;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.s = ByteBuffer.allocate(i8);
                        }
                        this.s.position(0);
                        this.s.putShort(s2);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            s = this.n0;
                            if (i9 >= s) {
                                break;
                            }
                            int E = jd8Var2.E();
                            int i11 = i9 % 2;
                            int i12 = i6;
                            ByteBuffer byteBuffer2 = this.s;
                            int i13 = E - i10;
                            if (i11 == 0) {
                                byteBuffer2.putShort((short) i13);
                            } else {
                                byteBuffer2.putInt(i13);
                            }
                            i9++;
                            i10 = E;
                            i6 = i12;
                        }
                        i2 = i6;
                        int i14 = (i - this.h0) - i10;
                        int i15 = s % 2;
                        ByteBuffer byteBuffer3 = this.s;
                        if (i15 == 1) {
                            byteBuffer3.putInt(i14);
                        } else {
                            byteBuffer3.putShort((short) i14);
                            this.s.putInt(0);
                        }
                        byte[] array = this.s.array();
                        jd8 jd8Var4 = this.q;
                        jd8Var4.L(i8, array);
                        rkcVar.b(jd8Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = ky6Var.k;
                if (bArr != null) {
                    jd8Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(ky6Var.c) ? z : ky6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (jd8Var.c + i) - this.h0;
                jd8Var2.K(4);
                byte[] bArr2 = jd8Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & v18.d4);
                bArr2[1] = (byte) ((i16 >> 16) & v18.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & v18.d4);
                bArr2[3] = (byte) (i16 & v18.d4);
                rkcVar.b(jd8Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + jd8Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(ky6Var.c) && !"V_MPEGH/ISO/HEVC".equals(ky6Var.c)) {
            if (ky6Var.W != null) {
                nif.q(jd8Var.c == 0);
                ky6Var.W.c(tf3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = jd8Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    rkcVar.e(f2, jd8Var);
                } else {
                    f2 = rkcVar.f(tf3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            jd8 jd8Var5 = this.j;
            byte[] bArr3 = jd8Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = ky6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, jd8Var.a());
                    tf3Var.f(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        jd8Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    jd8Var5.N(0);
                    this.j0 = jd8Var5.E();
                    jd8 jd8Var6 = this.i;
                    jd8Var6.N(0);
                    rkcVar.e(4, jd8Var6);
                    this.i0 += 4;
                } else {
                    int a2 = jd8Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        rkcVar.e(f, jd8Var);
                    } else {
                        f = rkcVar.f(tf3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(ky6Var.c)) {
            jd8 jd8Var7 = this.l;
            jd8Var7.N(0);
            rkcVar.e(4, jd8Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(tf3 tf3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        jd8 jd8Var = this.o;
        byte[] bArr2 = jd8Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            jd8Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        tf3Var.f(jd8Var.a, bArr.length, i, false);
        jd8Var.N(0);
        jd8Var.M(length);
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
