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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tt6 implements za4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public pt6 A;
    public st6 B;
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
    public final od3 a;
    public int[] a0;
    public final pqc b;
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
    public final drb h;
    public int h0;
    public final m88 i;
    public int i0;
    public final m88 j;
    public int j0;
    public final m88 k;
    public boolean k0;
    public final m88 l;
    public boolean l0;
    public final m88 m;
    public boolean m0;
    public final m88 n;
    public short n0;
    public final m88 o;
    public byte o0;
    public final m88 p;
    public boolean p0;
    public final m88 q;
    public bb4 q0;
    public final m88 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = spc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        xr1.r(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        xr1.r(xw7.J2, hashMap, "htc_video_rotA-180", xw7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public tt6(drb drbVar, int i) {
        od3 od3Var = new od3();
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
        this.a = od3Var;
        od3Var.d = new en4(this, (byte) 13);
        this.h = drbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new pqc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new m88(4);
        this.l = new m88(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new m88(4);
        this.i = new m88(eud.a);
        this.j = new m88(4);
        this.n = new m88();
        this.o = new m88();
        this.p = new m88(8);
        this.q = new m88();
        this.r = new m88();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        vaf.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = spc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // za4
    public final int b(ab4 ab4Var, b31 b31Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            sd3 sd3Var = (sd3) ab4Var;
            boolean a = this.a.a(sd3Var);
            if (a) {
                long j = sd3Var.d;
                if (this.Q) {
                    this.R = j;
                    b31Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        b31Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((sd3) ab4Var).d;
                if (this.M) {
                    this.O = j3;
                    b31Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        b31Var.a = j4;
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
            st6 st6Var = (st6) sparseArray.valueAt(i);
            st6Var.d0.getClass();
            gjc gjcVar = st6Var.W;
            if (gjcVar != null) {
                gjcVar.a(st6Var.d0, st6Var.l);
            }
            i++;
        }
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        qd qdVar = new qd((byte) 14);
        m88 m88Var = (m88) qdVar.c;
        sd3 sd3Var = (sd3) ab4Var;
        long j = sd3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        sd3Var.d(m88Var.a, 0, 4, false);
        long C = m88Var.C();
        qdVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = qdVar.b + 1;
                qdVar.b = i2;
                if (i2 == i) {
                    break;
                }
                sd3Var.d(m88Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (m88Var.a[0] & 255);
            } else {
                long p0 = qdVar.p0(sd3Var);
                long j3 = qdVar.b;
                if (p0 != Long.MIN_VALUE && (j == -1 || j3 + p0 < j)) {
                    while (true) {
                        long j4 = qdVar.b;
                        long j5 = j3 + p0;
                        if (j4 < j5) {
                            if (qdVar.p0(sd3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long p02 = qdVar.p0(sd3Var);
                            if (p02 < 0 || p02 > 2147483647L) {
                                break;
                            }
                            if (p02 != 0) {
                                int i3 = (int) p02;
                                sd3Var.a(i3, false);
                                qdVar.b += i3;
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

    @Override // za4
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        od3 od3Var = this.a;
        od3Var.e = (byte) 0;
        od3Var.b.clear();
        pqc pqcVar = od3Var.c;
        pqcVar.a = false;
        pqcVar.b = 0;
        pqc pqcVar2 = this.b;
        pqcVar2.a = false;
        pqcVar2.b = 0;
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
            gjc gjcVar = ((st6) sparseArray.valueAt(i)).W;
            if (gjcVar != null) {
                gjcVar.b = false;
                gjcVar.c = 0;
            }
            i++;
        }
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        if (this.g) {
            bb4Var = new sl4(bb4Var, this.h);
        }
        this.q0 = bb4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw p88.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw p88.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(st6 st6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        gjc gjcVar = st6Var.W;
        if (gjcVar != null) {
            gjcVar.b(st6Var.d0, j, i, i2, i3, st6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(st6Var.c) || "S_TEXT/ASS".equals(st6Var.c) || "S_TEXT/SSA".equals(st6Var.c) || "S_TEXT/WEBVTT".equals(st6Var.c)) {
                if (this.Z > 1) {
                    rtd.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        rtd.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = st6Var.c;
                        m88 m88Var = this.o;
                        byte[] bArr = m88Var.a;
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
                                ze8.h();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = m88Var.b;
                        while (true) {
                            if (i6 < m88Var.c) {
                                if (m88Var.a[i6] == 0) {
                                    m88Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        st6Var.d0.e(m88Var.c, m88Var);
                        i5 = i2 + m88Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            m88 m88Var2 = this.r;
                            if (i7 > 1) {
                                m88Var2.K(0);
                            } else {
                                int i8 = m88Var2.c;
                                st6Var.d0.b(m88Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        st6Var.d0.a(j, i, i5, i3, st6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            st6Var.d0.a(j, i, i5, i3, st6Var.l);
        }
        this.U = true;
    }

    public final pt6 k(int i) {
        pt6 pt6Var = this.A;
        if (pt6Var != null) {
            return pt6Var;
        }
        throw p88.a("Element " + i + " must be in an EditionEntry", null);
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
                bb4 bb4Var = this.q0;
                bb4Var.getClass();
                bb4Var.j0();
                this.z = false;
                return;
            }
            if (((st6) sparseArray.valueAt(i)).X) {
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
        bb4 bb4Var = this.q0;
        bb4Var.getClass();
        bb4Var.u0(new zd0(this.x));
        this.C = true;
    }

    public final void n(sd3 sd3Var, int i) {
        m88 m88Var = this.k;
        if (m88Var.c >= i) {
            return;
        }
        byte[] bArr = m88Var.a;
        if (bArr.length < i) {
            m88Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = m88Var.a;
        int i2 = m88Var.c;
        sd3Var.c(bArr2, i2, i - i2, false);
        m88Var.M(i);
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
            throw p88.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = spc.a;
        return spc.b0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(st6 st6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        pn7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!st6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    pt6 pt6Var = (pt6) longSparseArray.valueAt(i2);
                    long j7 = pt6Var.e;
                    if (j7 == 0 || j7 == st6Var.e) {
                        long j8 = pt6Var.b;
                        String str = spc.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = pt6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new cl1(j9, j10, pt6Var.d, pt6Var.f != null ? new z56(pt6Var.g, pt6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    is4 is4Var = st6Var.e0;
                    is4Var.getClass();
                    hs4 a2 = is4Var.a();
                    pn7 pn7Var = st6Var.e0.m;
                    a2.l = pn7Var != null ? pn7Var.a((nn7[]) arrayList.toArray(new al1[0])) : new pn7(arrayList);
                    st6Var.e0 = new is4(a2);
                    st6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (st6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(st6Var.d);
        if (st6Var.Z || list == null || list.isEmpty()) {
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
                qt6 qt6Var = (qt6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = qt6Var.a;
                z = z5;
                int i5 = i;
                long j17 = qt6Var.c;
                long j18 = j12;
                long j19 = qt6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    qt6 qt6Var2 = (qt6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (qt6Var2.b + qt6Var2.c) - (j19 + j17);
                    j5 = qt6Var2.a - j16;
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
                j2 = ((qt6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    is4 is4Var2 = st6Var.e0;
                    is4Var2.getClass();
                    pn7 pn7Var2 = is4Var2.m;
                    g4c g4cVar = new g4c(j2);
                    if (pn7Var2 == null) {
                        z2 = true;
                        nn7[] nn7VarArr = new nn7[1];
                        nn7VarArr[r29] = g4cVar;
                        a = new pn7(nn7VarArr);
                    } else {
                        z2 = true;
                        nn7[] nn7VarArr2 = new nn7[1];
                        nn7VarArr2[r29] = g4cVar;
                        a = pn7Var2.a(nn7VarArr2);
                    }
                    hs4 a3 = st6Var.e0.a();
                    a3.l = a;
                    st6Var.e0 = new is4(a3);
                    st6Var.Z = z2;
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
    public final int r(sd3 sd3Var, st6 st6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(st6Var.c)) {
            s(sd3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(st6Var.c) || "S_TEXT/SSA".equals(st6Var.c)) {
            s(sd3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(st6Var.c)) {
            s(sd3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (st6Var.X) {
            st6Var.e0.getClass();
            is4 j = nkc.j(sd3Var, i, st6Var.e0);
            st6Var.e0 = j;
            st6Var.d0.g(j);
            st6Var.X = false;
            l();
        }
        wec wecVar = st6Var.d0;
        boolean z2 = this.k0;
        m88 m88Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = st6Var.j;
            m88 m88Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    sd3Var.c(m88Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = m88Var2.a[0];
                    if ((b & 128) == 128) {
                        throw p88.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        m88 m88Var3 = this.p;
                        sd3Var.c(m88Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        m88Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        m88Var2.N(0);
                        wecVar.b(m88Var2, 1, 1);
                        this.i0++;
                        m88Var3.N(0);
                        wecVar.b(m88Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            sd3Var.c(m88Var2.a, 0, 1, false);
                            this.h0++;
                            m88Var2.N(0);
                            this.n0 = m88Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        m88Var2.K(i7);
                        sd3Var.c(m88Var2.a, 0, i7, false);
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
                            int E = m88Var2.E();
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
                        m88 m88Var4 = this.q;
                        m88Var4.L(i8, array);
                        wecVar.b(m88Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = st6Var.k;
                if (bArr != null) {
                    m88Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(st6Var.c) ? z : st6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (m88Var.c + i) - this.h0;
                m88Var2.K(4);
                byte[] bArr2 = m88Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & xw7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & xw7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & xw7.d4);
                bArr2[3] = (byte) (i16 & xw7.d4);
                wecVar.b(m88Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + m88Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(st6Var.c) && !"V_MPEGH/ISO/HEVC".equals(st6Var.c)) {
            if (st6Var.W != null) {
                vaf.p(m88Var.c == 0);
                st6Var.W.c(sd3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = m88Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    wecVar.e(f2, m88Var);
                } else {
                    f2 = wecVar.f(sd3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            m88 m88Var5 = this.j;
            byte[] bArr3 = m88Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = st6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, m88Var.a());
                    sd3Var.c(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        m88Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    m88Var5.N(0);
                    this.j0 = m88Var5.E();
                    m88 m88Var6 = this.i;
                    m88Var6.N(0);
                    wecVar.e(4, m88Var6);
                    this.i0 += 4;
                } else {
                    int a2 = m88Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        wecVar.e(f, m88Var);
                    } else {
                        f = wecVar.f(sd3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(st6Var.c)) {
            m88 m88Var7 = this.l;
            m88Var7.N(0);
            wecVar.e(4, m88Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(sd3 sd3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        m88 m88Var = this.o;
        byte[] bArr2 = m88Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            m88Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        sd3Var.c(m88Var.a, bArr.length, i, false);
        m88Var.N(0);
        m88Var.M(length);
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
