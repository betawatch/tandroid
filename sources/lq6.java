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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lq6 implements ia4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public hq6 A;
    public kq6 B;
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
    public final dd3 a;
    public int[] a0;
    public final zkc b;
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
    public final hmb h;
    public int h0;
    public final r48 i;
    public int i0;
    public final r48 j;
    public int j0;
    public final r48 k;
    public boolean k0;
    public final r48 l;
    public boolean l0;
    public final r48 m;
    public boolean m0;
    public final r48 n;
    public short n0;
    public final r48 o;
    public byte o0;
    public final r48 p;
    public boolean p0;
    public final r48 q;
    public ka4 q0;
    public final r48 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = dkc.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        iq1.r(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        iq1.r(yt7.J2, hashMap, "htc_video_rotA-180", yt7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public lq6(hmb hmbVar, int i) {
        dd3 dd3Var = new dd3();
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
        this.a = dd3Var;
        dd3Var.d = new ad3(this, (byte) 21);
        this.h = hmbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new zkc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new r48(4);
        this.l = new r48(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new r48(4);
        this.i = new r48(fod.a);
        this.j = new r48(4);
        this.n = new r48();
        this.o = new r48();
        this.p = new r48(8);
        this.q = new r48();
        this.r = new r48();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        u4f.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = dkc.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // ia4
    public final int b(ja4 ja4Var, z21 z21Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            hd3 hd3Var = (hd3) ja4Var;
            boolean a = this.a.a(hd3Var);
            if (a) {
                long j = hd3Var.d;
                if (this.Q) {
                    this.R = j;
                    z21Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        z21Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((hd3) ja4Var).d;
                if (this.M) {
                    this.O = j3;
                    z21Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        z21Var.a = j4;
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
            kq6 kq6Var = (kq6) sparseArray.valueAt(i);
            kq6Var.d0.getClass();
            ydc ydcVar = kq6Var.W;
            if (ydcVar != null) {
                ydcVar.a(kq6Var.d0, kq6Var.l);
            }
            i++;
        }
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        rd rdVar = new rd((byte) 15);
        r48 r48Var = (r48) rdVar.c;
        hd3 hd3Var = (hd3) ja4Var;
        long j = hd3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        hd3Var.d(r48Var.a, 0, 4, false);
        long C = r48Var.C();
        rdVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = rdVar.b + 1;
                rdVar.b = i2;
                if (i2 == i) {
                    break;
                }
                hd3Var.d(r48Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (r48Var.a[0] & 255);
            } else {
                long q0 = rdVar.q0(hd3Var);
                long j3 = rdVar.b;
                if (q0 != Long.MIN_VALUE && (j == -1 || j3 + q0 < j)) {
                    while (true) {
                        long j4 = rdVar.b;
                        long j5 = j3 + q0;
                        if (j4 < j5) {
                            if (rdVar.q0(hd3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long q02 = rdVar.q0(hd3Var);
                            if (q02 < 0 || q02 > 2147483647L) {
                                break;
                            }
                            if (q02 != 0) {
                                int i3 = (int) q02;
                                hd3Var.a(i3, false);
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

    @Override // ia4
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        dd3 dd3Var = this.a;
        dd3Var.e = (byte) 0;
        dd3Var.b.clear();
        zkc zkcVar = dd3Var.c;
        zkcVar.a = false;
        zkcVar.b = 0;
        zkc zkcVar2 = this.b;
        zkcVar2.a = false;
        zkcVar2.b = 0;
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
            ydc ydcVar = ((kq6) sparseArray.valueAt(i)).W;
            if (ydcVar != null) {
                ydcVar.b = false;
                ydcVar.c = 0;
            }
            i++;
        }
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        if (this.g) {
            ka4Var = new dl4(ka4Var, this.h);
        }
        this.q0 = ka4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw u48.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw u48.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(kq6 kq6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        ydc ydcVar = kq6Var.W;
        if (ydcVar != null) {
            ydcVar.b(kq6Var.d0, j, i, i2, i3, kq6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(kq6Var.c) || "S_TEXT/ASS".equals(kq6Var.c) || "S_TEXT/SSA".equals(kq6Var.c) || "S_TEXT/WEBVTT".equals(kq6Var.c)) {
                if (this.Z > 1) {
                    vnd.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        vnd.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = kq6Var.c;
                        r48 r48Var = this.o;
                        byte[] bArr = r48Var.a;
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
                                hb8.i();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = r48Var.b;
                        while (true) {
                            if (i6 < r48Var.c) {
                                if (r48Var.a[i6] == 0) {
                                    r48Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        kq6Var.d0.e(r48Var.c, r48Var);
                        i5 = i2 + r48Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            r48 r48Var2 = this.r;
                            if (i7 > 1) {
                                r48Var2.K(0);
                            } else {
                                int i8 = r48Var2.c;
                                kq6Var.d0.b(r48Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        kq6Var.d0.a(j, i, i5, i3, kq6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            kq6Var.d0.a(j, i, i5, i3, kq6Var.l);
        }
        this.U = true;
    }

    public final hq6 k(int i) {
        hq6 hq6Var = this.A;
        if (hq6Var != null) {
            return hq6Var;
        }
        throw u48.a("Element " + i + " must be in an EditionEntry", null);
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
                ka4 ka4Var = this.q0;
                ka4Var.getClass();
                ka4Var.B();
                this.z = false;
                return;
            }
            if (((kq6) sparseArray.valueAt(i)).X) {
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
        ka4 ka4Var = this.q0;
        ka4Var.getClass();
        ka4Var.l0(new td0(this.x));
        this.C = true;
    }

    public final void n(hd3 hd3Var, int i) {
        r48 r48Var = this.k;
        if (r48Var.c >= i) {
            return;
        }
        byte[] bArr = r48Var.a;
        if (bArr.length < i) {
            r48Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = r48Var.a;
        int i2 = r48Var.c;
        hd3Var.c(bArr2, i2, i - i2, false);
        r48Var.M(i);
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
            throw u48.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = dkc.a;
        return dkc.b0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(kq6 kq6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        rk7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!kq6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    hq6 hq6Var = (hq6) longSparseArray.valueAt(i2);
                    long j7 = hq6Var.e;
                    if (j7 == 0 || j7 == kq6Var.e) {
                        long j8 = hq6Var.b;
                        String str = dkc.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = hq6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new al1(j9, j10, hq6Var.d, hq6Var.f != null ? new j36(hq6Var.g, hq6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    or4 or4Var = kq6Var.e0;
                    or4Var.getClass();
                    nr4 a2 = or4Var.a();
                    rk7 rk7Var = kq6Var.e0.m;
                    a2.l = rk7Var != null ? rk7Var.a((pk7[]) arrayList.toArray(new yk1[0])) : new rk7(arrayList);
                    kq6Var.e0 = new or4(a2);
                    kq6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (kq6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(kq6Var.d);
        if (kq6Var.Z || list == null || list.isEmpty()) {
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
                iq6 iq6Var = (iq6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = iq6Var.a;
                z = z5;
                int i5 = i;
                long j17 = iq6Var.c;
                long j18 = j12;
                long j19 = iq6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    iq6 iq6Var2 = (iq6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (iq6Var2.b + iq6Var2.c) - (j19 + j17);
                    j5 = iq6Var2.a - j16;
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
                j2 = ((iq6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    or4 or4Var2 = kq6Var.e0;
                    or4Var2.getClass();
                    rk7 rk7Var2 = or4Var2.m;
                    fzb fzbVar = new fzb(j2);
                    if (rk7Var2 == null) {
                        z2 = true;
                        pk7[] pk7VarArr = new pk7[1];
                        pk7VarArr[r29] = fzbVar;
                        a = new rk7(pk7VarArr);
                    } else {
                        z2 = true;
                        pk7[] pk7VarArr2 = new pk7[1];
                        pk7VarArr2[r29] = fzbVar;
                        a = rk7Var2.a(pk7VarArr2);
                    }
                    nr4 a3 = kq6Var.e0.a();
                    a3.l = a;
                    kq6Var.e0 = new or4(a3);
                    kq6Var.Z = z2;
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
    public final int r(hd3 hd3Var, kq6 kq6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(kq6Var.c)) {
            s(hd3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(kq6Var.c) || "S_TEXT/SSA".equals(kq6Var.c)) {
            s(hd3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(kq6Var.c)) {
            s(hd3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (kq6Var.X) {
            kq6Var.e0.getClass();
            or4 h = ecd.h(hd3Var, i, kq6Var.e0);
            kq6Var.e0 = h;
            kq6Var.d0.g(h);
            kq6Var.X = false;
            l();
        }
        p9c p9cVar = kq6Var.d0;
        boolean z2 = this.k0;
        r48 r48Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = kq6Var.j;
            r48 r48Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    hd3Var.c(r48Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = r48Var2.a[0];
                    if ((b & 128) == 128) {
                        throw u48.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        r48 r48Var3 = this.p;
                        hd3Var.c(r48Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        r48Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        r48Var2.N(0);
                        p9cVar.b(r48Var2, 1, 1);
                        this.i0++;
                        r48Var3.N(0);
                        p9cVar.b(r48Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            hd3Var.c(r48Var2.a, 0, 1, false);
                            this.h0++;
                            r48Var2.N(0);
                            this.n0 = r48Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        r48Var2.K(i7);
                        hd3Var.c(r48Var2.a, 0, i7, false);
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
                            int E = r48Var2.E();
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
                        r48 r48Var4 = this.q;
                        r48Var4.L(i8, array);
                        p9cVar.b(r48Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = kq6Var.k;
                if (bArr != null) {
                    r48Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(kq6Var.c) ? z : kq6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (r48Var.c + i) - this.h0;
                r48Var2.K(4);
                byte[] bArr2 = r48Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & yt7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & yt7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & yt7.d4);
                bArr2[3] = (byte) (i16 & yt7.d4);
                p9cVar.b(r48Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + r48Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(kq6Var.c) && !"V_MPEGH/ISO/HEVC".equals(kq6Var.c)) {
            if (kq6Var.W != null) {
                u4f.p(r48Var.c == 0);
                kq6Var.W.c(hd3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = r48Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    p9cVar.e(f2, r48Var);
                } else {
                    f2 = p9cVar.f(hd3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            r48 r48Var5 = this.j;
            byte[] bArr3 = r48Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = kq6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, r48Var.a());
                    hd3Var.c(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        r48Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    r48Var5.N(0);
                    this.j0 = r48Var5.E();
                    r48 r48Var6 = this.i;
                    r48Var6.N(0);
                    p9cVar.e(4, r48Var6);
                    this.i0 += 4;
                } else {
                    int a2 = r48Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        p9cVar.e(f, r48Var);
                    } else {
                        f = p9cVar.f(hd3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(kq6Var.c)) {
            r48 r48Var7 = this.l;
            r48Var7.N(0);
            p9cVar.e(4, r48Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(hd3 hd3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        r48 r48Var = this.o;
        byte[] bArr2 = r48Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            r48Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        hd3Var.c(r48Var.a, bArr.length, i, false);
        r48Var.N(0);
        r48Var.M(length);
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
