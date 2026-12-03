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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class up6 implements fa4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public qp6 A;
    public tp6 B;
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
    public final xc3 a;
    public int[] a0;
    public final djc b;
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
    public final mkb h;
    public int h0;
    public final d38 i;
    public int i0;
    public final d38 j;
    public int j0;
    public final d38 k;
    public boolean k0;
    public final d38 l;
    public boolean l0;
    public final d38 m;
    public boolean m0;
    public final d38 n;
    public short n0;
    public final d38 o;
    public byte o0;
    public final d38 p;
    public boolean p0;
    public final d38 q;
    public ha4 q0;
    public final d38 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = hic.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        cq1.q(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        cq1.q(es7.J2, hashMap, "htc_video_rotA-180", es7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public up6(mkb mkbVar, int i) {
        xc3 xc3Var = new xc3();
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
        this.a = xc3Var;
        xc3Var.d = new nz3(this, (byte) 18);
        this.h = mkbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new djc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new d38(4);
        this.l = new d38(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new d38(4);
        this.i = new d38(lmd.a);
        this.j = new d38(4);
        this.n = new d38();
        this.o = new d38();
        this.p = new d38(8);
        this.q = new d38();
        this.r = new d38();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        w2f.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = hic.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // fa4
    public final int b(ga4 ga4Var, t21 t21Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            bd3 bd3Var = (bd3) ga4Var;
            boolean a = this.a.a(bd3Var);
            if (a) {
                long j = bd3Var.d;
                if (this.Q) {
                    this.R = j;
                    t21Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        t21Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((bd3) ga4Var).d;
                if (this.M) {
                    this.O = j3;
                    t21Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        t21Var.a = j4;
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
            tp6 tp6Var = (tp6) sparseArray.valueAt(i);
            tp6Var.d0.getClass();
            ecc eccVar = tp6Var.W;
            if (eccVar != null) {
                eccVar.a(tp6Var.d0, tp6Var.l);
            }
            i++;
        }
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        ld ldVar = new ld((byte) 15);
        d38 d38Var = (d38) ldVar.c;
        bd3 bd3Var = (bd3) ga4Var;
        long j = bd3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        bd3Var.d(d38Var.a, 0, 4, false);
        long C = d38Var.C();
        ldVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = ldVar.b + 1;
                ldVar.b = i2;
                if (i2 == i) {
                    break;
                }
                bd3Var.d(d38Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (d38Var.a[0] & 255);
            } else {
                long q0 = ldVar.q0(bd3Var);
                long j3 = ldVar.b;
                if (q0 != Long.MIN_VALUE && (j == -1 || j3 + q0 < j)) {
                    while (true) {
                        long j4 = ldVar.b;
                        long j5 = j3 + q0;
                        if (j4 < j5) {
                            if (ldVar.q0(bd3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long q02 = ldVar.q0(bd3Var);
                            if (q02 < 0 || q02 > 2147483647L) {
                                break;
                            }
                            if (q02 != 0) {
                                int i3 = (int) q02;
                                bd3Var.a(i3, false);
                                ldVar.b += i3;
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

    @Override // fa4
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        xc3 xc3Var = this.a;
        xc3Var.e = (byte) 0;
        xc3Var.b.clear();
        djc djcVar = xc3Var.c;
        djcVar.a = false;
        djcVar.b = 0;
        djc djcVar2 = this.b;
        djcVar2.a = false;
        djcVar2.b = 0;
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
            ecc eccVar = ((tp6) sparseArray.valueAt(i)).W;
            if (eccVar != null) {
                eccVar.b = false;
                eccVar.c = 0;
            }
            i++;
        }
    }

    @Override // fa4
    public final List e() {
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        if (this.g) {
            ha4Var = new qk4(ha4Var, this.h);
        }
        this.q0 = ha4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw g38.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw g38.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(tp6 tp6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        ecc eccVar = tp6Var.W;
        if (eccVar != null) {
            eccVar.b(tp6Var.d0, j, i, i2, i3, tp6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(tp6Var.c) || "S_TEXT/ASS".equals(tp6Var.c) || "S_TEXT/SSA".equals(tp6Var.c) || "S_TEXT/WEBVTT".equals(tp6Var.c)) {
                if (this.Z > 1) {
                    bmd.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        bmd.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = tp6Var.c;
                        d38 d38Var = this.o;
                        byte[] bArr = d38Var.a;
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
                                zf8.d();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = d38Var.b;
                        while (true) {
                            if (i6 < d38Var.c) {
                                if (d38Var.a[i6] == 0) {
                                    d38Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        tp6Var.d0.e(d38Var.c, d38Var);
                        i5 = i2 + d38Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            d38 d38Var2 = this.r;
                            if (i7 > 1) {
                                d38Var2.K(0);
                            } else {
                                int i8 = d38Var2.c;
                                tp6Var.d0.b(d38Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        tp6Var.d0.a(j, i, i5, i3, tp6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            tp6Var.d0.a(j, i, i5, i3, tp6Var.l);
        }
        this.U = true;
    }

    public final qp6 k(int i) {
        qp6 qp6Var = this.A;
        if (qp6Var != null) {
            return qp6Var;
        }
        throw g38.a("Element " + i + " must be in an EditionEntry", null);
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
                ha4 ha4Var = this.q0;
                ha4Var.getClass();
                ha4Var.B();
                this.z = false;
                return;
            }
            if (((tp6) sparseArray.valueAt(i)).X) {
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
        ha4 ha4Var = this.q0;
        ha4Var.getClass();
        ha4Var.m0(new nd0(this.x));
        this.C = true;
    }

    public final void n(bd3 bd3Var, int i) {
        d38 d38Var = this.k;
        if (d38Var.c >= i) {
            return;
        }
        byte[] bArr = d38Var.a;
        if (bArr.length < i) {
            d38Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = d38Var.a;
        int i2 = d38Var.c;
        bd3Var.c(bArr2, i2, i - i2, false);
        d38Var.M(i);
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
            throw g38.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = hic.a;
        return hic.b0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(tp6 tp6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        ak7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!tp6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    qp6 qp6Var = (qp6) longSparseArray.valueAt(i2);
                    long j7 = qp6Var.e;
                    if (j7 == 0 || j7 == tp6Var.e) {
                        long j8 = qp6Var.b;
                        String str = hic.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = qp6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new uk1(j9, j10, qp6Var.d, qp6Var.f != null ? new u26(qp6Var.g, qp6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    dr4 dr4Var = tp6Var.e0;
                    dr4Var.getClass();
                    cr4 a2 = dr4Var.a();
                    ak7 ak7Var = tp6Var.e0.m;
                    a2.l = ak7Var != null ? ak7Var.a((yj7[]) arrayList.toArray(new sk1[0])) : new ak7(arrayList);
                    tp6Var.e0 = new dr4(a2);
                    tp6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (tp6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(tp6Var.d);
        if (tp6Var.Z || list == null || list.isEmpty()) {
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
                rp6 rp6Var = (rp6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = rp6Var.a;
                z = z5;
                int i5 = i;
                long j17 = rp6Var.c;
                long j18 = j12;
                long j19 = rp6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    rp6 rp6Var2 = (rp6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (rp6Var2.b + rp6Var2.c) - (j19 + j17);
                    j5 = rp6Var2.a - j16;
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
                j2 = ((rp6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    dr4 dr4Var2 = tp6Var.e0;
                    dr4Var2.getClass();
                    ak7 ak7Var2 = dr4Var2.m;
                    ixb ixbVar = new ixb(j2);
                    if (ak7Var2 == null) {
                        z2 = true;
                        yj7[] yj7VarArr = new yj7[1];
                        yj7VarArr[r29] = ixbVar;
                        a = new ak7(yj7VarArr);
                    } else {
                        z2 = true;
                        yj7[] yj7VarArr2 = new yj7[1];
                        yj7VarArr2[r29] = ixbVar;
                        a = ak7Var2.a(yj7VarArr2);
                    }
                    cr4 a3 = tp6Var.e0.a();
                    a3.l = a;
                    tp6Var.e0 = new dr4(a3);
                    tp6Var.Z = z2;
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
    public final int r(bd3 bd3Var, tp6 tp6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(tp6Var.c)) {
            s(bd3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(tp6Var.c) || "S_TEXT/SSA".equals(tp6Var.c)) {
            s(bd3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(tp6Var.c)) {
            s(bd3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (tp6Var.X) {
            tp6Var.e0.getClass();
            dr4 h = kad.h(bd3Var, i, tp6Var.e0);
            tp6Var.e0 = h;
            tp6Var.d0.g(h);
            tp6Var.X = false;
            l();
        }
        v7c v7cVar = tp6Var.d0;
        boolean z2 = this.k0;
        d38 d38Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = tp6Var.j;
            d38 d38Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    bd3Var.c(d38Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = d38Var2.a[0];
                    if ((b & 128) == 128) {
                        throw g38.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        d38 d38Var3 = this.p;
                        bd3Var.c(d38Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        d38Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        d38Var2.N(0);
                        v7cVar.b(d38Var2, 1, 1);
                        this.i0++;
                        d38Var3.N(0);
                        v7cVar.b(d38Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            bd3Var.c(d38Var2.a, 0, 1, false);
                            this.h0++;
                            d38Var2.N(0);
                            this.n0 = d38Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        d38Var2.K(i7);
                        bd3Var.c(d38Var2.a, 0, i7, false);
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
                            int E = d38Var2.E();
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
                        d38 d38Var4 = this.q;
                        d38Var4.L(i8, array);
                        v7cVar.b(d38Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = tp6Var.k;
                if (bArr != null) {
                    d38Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(tp6Var.c) ? z : tp6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (d38Var.c + i) - this.h0;
                d38Var2.K(4);
                byte[] bArr2 = d38Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & es7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & es7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & es7.d4);
                bArr2[3] = (byte) (i16 & es7.d4);
                v7cVar.b(d38Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + d38Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(tp6Var.c) && !"V_MPEGH/ISO/HEVC".equals(tp6Var.c)) {
            if (tp6Var.W != null) {
                w2f.p(d38Var.c == 0);
                tp6Var.W.c(bd3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = d38Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    v7cVar.e(f2, d38Var);
                } else {
                    f2 = v7cVar.f(bd3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            d38 d38Var5 = this.j;
            byte[] bArr3 = d38Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = tp6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, d38Var.a());
                    bd3Var.c(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        d38Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    d38Var5.N(0);
                    this.j0 = d38Var5.E();
                    d38 d38Var6 = this.i;
                    d38Var6.N(0);
                    v7cVar.e(4, d38Var6);
                    this.i0 += 4;
                } else {
                    int a2 = d38Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        v7cVar.e(f, d38Var);
                    } else {
                        f = v7cVar.f(bd3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(tp6Var.c)) {
            d38 d38Var7 = this.l;
            d38Var7.N(0);
            v7cVar.e(4, d38Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(bd3 bd3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        d38 d38Var = this.o;
        byte[] bArr2 = d38Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            d38Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        bd3Var.c(d38Var.a, bArr.length, i, false);
        d38Var.N(0);
        d38Var.M(length);
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
