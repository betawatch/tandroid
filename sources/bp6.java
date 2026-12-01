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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bp6 implements l94 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public xo6 A;
    public ap6 B;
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
    public final ec3 a;
    public int[] a0;
    public final fic b;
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
    public final sjb h;
    public int h0;
    public final m28 i;
    public int i0;
    public final m28 j;
    public int j0;
    public final m28 k;
    public boolean k0;
    public final m28 l;
    public boolean l0;
    public final m28 m;
    public boolean m0;
    public final m28 n;
    public short n0;
    public final m28 o;
    public byte o0;
    public final m28 p;
    public boolean p0;
    public final m28 q;
    public n94 q0;
    public final m28 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = jhc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        pp1.q(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        pp1.q(nr7.J2, hashMap, "htc_video_rotA-180", nr7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public bp6(sjb sjbVar, int i) {
        ec3 ec3Var = new ec3();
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
        this.a = ec3Var;
        ec3Var.d = new tq3(this);
        this.h = sjbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new fic();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new m28(4);
        this.l = new m28(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new m28(4);
        this.i = new m28(kld.a);
        this.j = new m28(4);
        this.n = new m28();
        this.o = new m28();
        this.p = new m28(8);
        this.q = new m28();
        this.r = new m28();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        x1f.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = jhc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // l94
    public final int b(m94 m94Var, h21 h21Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            ic3 ic3Var = (ic3) m94Var;
            boolean a = this.a.a(ic3Var);
            if (a) {
                long j = ic3Var.d;
                if (this.Q) {
                    this.R = j;
                    h21Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        h21Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((ic3) m94Var).d;
                if (this.M) {
                    this.O = j3;
                    h21Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        h21Var.a = j4;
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
            ap6 ap6Var = (ap6) sparseArray.valueAt(i);
            ap6Var.d0.getClass();
            ibc ibcVar = ap6Var.W;
            if (ibcVar != null) {
                ibcVar.a(ap6Var.d0, ap6Var.l);
            }
            i++;
        }
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        dd ddVar = new dd((byte) 16);
        m28 m28Var = (m28) ddVar.c;
        ic3 ic3Var = (ic3) m94Var;
        long j = ic3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        ic3Var.d(m28Var.a, 0, 4, false);
        long C = m28Var.C();
        ddVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = ddVar.b + 1;
                ddVar.b = i2;
                if (i2 == i) {
                    break;
                }
                ic3Var.d(m28Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (m28Var.a[0] & 255);
            } else {
                long p0 = ddVar.p0(ic3Var);
                long j3 = ddVar.b;
                if (p0 != Long.MIN_VALUE && (j == -1 || j3 + p0 < j)) {
                    while (true) {
                        long j4 = ddVar.b;
                        long j5 = j3 + p0;
                        if (j4 < j5) {
                            if (ddVar.p0(ic3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long p02 = ddVar.p0(ic3Var);
                            if (p02 < 0 || p02 > 2147483647L) {
                                break;
                            }
                            if (p02 != 0) {
                                int i3 = (int) p02;
                                ic3Var.a(i3, false);
                                ddVar.b += i3;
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

    @Override // l94
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        ec3 ec3Var = this.a;
        ec3Var.e = (byte) 0;
        ec3Var.b.clear();
        fic ficVar = ec3Var.c;
        ficVar.a = false;
        ficVar.b = 0;
        fic ficVar2 = this.b;
        ficVar2.a = false;
        ficVar2.b = 0;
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
            ibc ibcVar = ((ap6) sparseArray.valueAt(i)).W;
            if (ibcVar != null) {
                ibcVar.b = false;
                ibcVar.c = 0;
            }
            i++;
        }
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        if (this.g) {
            n94Var = new wj4(n94Var, this.h);
        }
        this.q0 = n94Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw p28.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw p28.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(ap6 ap6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        ibc ibcVar = ap6Var.W;
        if (ibcVar != null) {
            ibcVar.b(ap6Var.d0, j, i, i2, i3, ap6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(ap6Var.c) || "S_TEXT/ASS".equals(ap6Var.c) || "S_TEXT/SSA".equals(ap6Var.c) || "S_TEXT/WEBVTT".equals(ap6Var.c)) {
                if (this.Z > 1) {
                    ald.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        ald.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = ap6Var.c;
                        m28 m28Var = this.o;
                        byte[] bArr = m28Var.a;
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
                                ze8.d();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = m28Var.b;
                        while (true) {
                            if (i6 < m28Var.c) {
                                if (m28Var.a[i6] == 0) {
                                    m28Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        ap6Var.d0.e(m28Var.c, m28Var);
                        i5 = i2 + m28Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            m28 m28Var2 = this.r;
                            if (i7 > 1) {
                                m28Var2.K(0);
                            } else {
                                int i8 = m28Var2.c;
                                ap6Var.d0.b(m28Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        ap6Var.d0.a(j, i, i5, i3, ap6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            ap6Var.d0.a(j, i, i5, i3, ap6Var.l);
        }
        this.U = true;
    }

    public final xo6 k(int i) {
        xo6 xo6Var = this.A;
        if (xo6Var != null) {
            return xo6Var;
        }
        throw p28.a("Element " + i + " must be in an EditionEntry", null);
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
                n94 n94Var = this.q0;
                n94Var.getClass();
                n94Var.B();
                this.z = false;
                return;
            }
            if (((ap6) sparseArray.valueAt(i)).X) {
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
        n94 n94Var = this.q0;
        n94Var.getClass();
        n94Var.f0(new ad0(this.x));
        this.C = true;
    }

    public final void n(ic3 ic3Var, int i) {
        m28 m28Var = this.k;
        if (m28Var.c >= i) {
            return;
        }
        byte[] bArr = m28Var.a;
        if (bArr.length < i) {
            m28Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = m28Var.a;
        int i2 = m28Var.c;
        ic3Var.c(bArr2, i2, i - i2, false);
        m28Var.M(i);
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
            throw p28.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = jhc.a;
        return jhc.b0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(ap6 ap6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        gj7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!ap6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    xo6 xo6Var = (xo6) longSparseArray.valueAt(i2);
                    long j7 = xo6Var.e;
                    if (j7 == 0 || j7 == ap6Var.e) {
                        long j8 = xo6Var.b;
                        String str = jhc.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = xo6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new hk1(j9, j10, xo6Var.d, xo6Var.f != null ? new a26(xo6Var.g, xo6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    kq4 kq4Var = ap6Var.e0;
                    kq4Var.getClass();
                    jq4 a2 = kq4Var.a();
                    gj7 gj7Var = ap6Var.e0.m;
                    a2.l = gj7Var != null ? gj7Var.a((ej7[]) arrayList.toArray(new fk1[0])) : new gj7(arrayList);
                    ap6Var.e0 = new kq4(a2);
                    ap6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (ap6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(ap6Var.d);
        if (ap6Var.Z || list == null || list.isEmpty()) {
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
                yo6 yo6Var = (yo6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = yo6Var.a;
                z = z5;
                int i5 = i;
                long j17 = yo6Var.c;
                long j18 = j12;
                long j19 = yo6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    yo6 yo6Var2 = (yo6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (yo6Var2.b + yo6Var2.c) - (j19 + j17);
                    j5 = yo6Var2.a - j16;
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
                j2 = ((yo6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    kq4 kq4Var2 = ap6Var.e0;
                    kq4Var2.getClass();
                    gj7 gj7Var2 = kq4Var2.m;
                    nwb nwbVar = new nwb(j2);
                    if (gj7Var2 == null) {
                        z2 = true;
                        ej7[] ej7VarArr = new ej7[1];
                        ej7VarArr[r29] = nwbVar;
                        a = new gj7(ej7VarArr);
                    } else {
                        z2 = true;
                        ej7[] ej7VarArr2 = new ej7[1];
                        ej7VarArr2[r29] = nwbVar;
                        a = gj7Var2.a(ej7VarArr2);
                    }
                    jq4 a3 = ap6Var.e0.a();
                    a3.l = a;
                    ap6Var.e0 = new kq4(a3);
                    ap6Var.Z = z2;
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
    public final int r(ic3 ic3Var, ap6 ap6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(ap6Var.c)) {
            s(ic3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(ap6Var.c) || "S_TEXT/SSA".equals(ap6Var.c)) {
            s(ic3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(ap6Var.c)) {
            s(ic3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (ap6Var.X) {
            ap6Var.e0.getClass();
            kq4 h = k9d.h(ic3Var, i, ap6Var.e0);
            ap6Var.e0 = h;
            ap6Var.d0.g(h);
            ap6Var.X = false;
            l();
        }
        a7c a7cVar = ap6Var.d0;
        boolean z2 = this.k0;
        m28 m28Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = ap6Var.j;
            m28 m28Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    ic3Var.c(m28Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = m28Var2.a[0];
                    if ((b & 128) == 128) {
                        throw p28.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        m28 m28Var3 = this.p;
                        ic3Var.c(m28Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        m28Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        m28Var2.N(0);
                        a7cVar.b(m28Var2, 1, 1);
                        this.i0++;
                        m28Var3.N(0);
                        a7cVar.b(m28Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            ic3Var.c(m28Var2.a, 0, 1, false);
                            this.h0++;
                            m28Var2.N(0);
                            this.n0 = m28Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        m28Var2.K(i7);
                        ic3Var.c(m28Var2.a, 0, i7, false);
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
                            int E = m28Var2.E();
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
                        m28 m28Var4 = this.q;
                        m28Var4.L(i8, array);
                        a7cVar.b(m28Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = ap6Var.k;
                if (bArr != null) {
                    m28Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(ap6Var.c) ? z : ap6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (m28Var.c + i) - this.h0;
                m28Var2.K(4);
                byte[] bArr2 = m28Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & nr7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & nr7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & nr7.d4);
                bArr2[3] = (byte) (i16 & nr7.d4);
                a7cVar.b(m28Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + m28Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(ap6Var.c) && !"V_MPEGH/ISO/HEVC".equals(ap6Var.c)) {
            if (ap6Var.W != null) {
                x1f.p(m28Var.c == 0);
                ap6Var.W.c(ic3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = m28Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    a7cVar.e(f2, m28Var);
                } else {
                    f2 = a7cVar.f(ic3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            m28 m28Var5 = this.j;
            byte[] bArr3 = m28Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = ap6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, m28Var.a());
                    ic3Var.c(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        m28Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    m28Var5.N(0);
                    this.j0 = m28Var5.E();
                    m28 m28Var6 = this.i;
                    m28Var6.N(0);
                    a7cVar.e(4, m28Var6);
                    this.i0 += 4;
                } else {
                    int a2 = m28Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        a7cVar.e(f, m28Var);
                    } else {
                        f = a7cVar.f(ic3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(ap6Var.c)) {
            m28 m28Var7 = this.l;
            m28Var7.N(0);
            a7cVar.e(4, m28Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(ic3 ic3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        m28 m28Var = this.o;
        byte[] bArr2 = m28Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            m28Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        ic3Var.c(m28Var.a, bArr.length, i, false);
        m28Var.N(0);
        m28Var.M(length);
    }

    @Override // l94
    public final l94 a() {
        return this;
    }

    @Override // l94
    public final void release() {
    }
}
