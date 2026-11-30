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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class an6 implements n84 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public wm6 A;
    public zm6 B;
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
    public final hb3 a;
    public int[] a0;
    public final tfc b;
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
    public final ghb h;
    public int h0;
    public final b08 i;
    public int i0;
    public final b08 j;
    public int j0;
    public final b08 k;
    public boolean k0;
    public final b08 l;
    public boolean l0;
    public final b08 m;
    public boolean m0;
    public final b08 n;
    public short n0;
    public final b08 o;
    public byte o0;
    public final b08 p;
    public boolean p0;
    public final b08 q;
    public p84 q0;
    public final b08 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = xec.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        dp1.q(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        dp1.q(ep7.J2, hashMap, "htc_video_rotA-180", ep7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public an6(ghb ghbVar, int i) {
        hb3 hb3Var = new hb3();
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
        this.a = hb3Var;
        hb3Var.d = new e44(this, (byte) 14);
        this.h = ghbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new tfc();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new b08(4);
        this.l = new b08(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new b08(4);
        this.i = new b08(oid.a);
        this.j = new b08(4);
        this.n = new b08();
        this.o = new b08();
        this.p = new b08(8);
        this.q = new b08();
        this.r = new b08();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        yye.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = xec.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // n84
    public final int b(o84 o84Var, w11 w11Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            lb3 lb3Var = (lb3) o84Var;
            boolean a = this.a.a(lb3Var);
            if (a) {
                long j = lb3Var.d;
                if (this.Q) {
                    this.R = j;
                    w11Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        w11Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((lb3) o84Var).d;
                if (this.M) {
                    this.O = j3;
                    w11Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        w11Var.a = j4;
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
            zm6 zm6Var = (zm6) sparseArray.valueAt(i);
            zm6Var.d0.getClass();
            w8c w8cVar = zm6Var.W;
            if (w8cVar != null) {
                w8cVar.a(zm6Var.d0, zm6Var.l);
            }
            i++;
        }
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        dd ddVar = new dd((byte) 16);
        b08 b08Var = (b08) ddVar.c;
        lb3 lb3Var = (lb3) o84Var;
        long j = lb3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        lb3Var.d(b08Var.a, 0, 4, false);
        long C = b08Var.C();
        ddVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = ddVar.b + 1;
                ddVar.b = i2;
                if (i2 == i) {
                    break;
                }
                lb3Var.d(b08Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (b08Var.a[0] & 255);
            } else {
                long q0 = ddVar.q0(lb3Var);
                long j3 = ddVar.b;
                if (q0 != Long.MIN_VALUE && (j == -1 || j3 + q0 < j)) {
                    while (true) {
                        long j4 = ddVar.b;
                        long j5 = j3 + q0;
                        if (j4 < j5) {
                            if (ddVar.q0(lb3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long q02 = ddVar.q0(lb3Var);
                            if (q02 < 0 || q02 > 2147483647L) {
                                break;
                            }
                            if (q02 != 0) {
                                int i3 = (int) q02;
                                lb3Var.a(i3, false);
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

    @Override // n84
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        hb3 hb3Var = this.a;
        hb3Var.e = (byte) 0;
        hb3Var.b.clear();
        tfc tfcVar = hb3Var.c;
        tfcVar.a = false;
        tfcVar.b = 0;
        tfc tfcVar2 = this.b;
        tfcVar2.a = false;
        tfcVar2.b = 0;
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
            w8c w8cVar = ((zm6) sparseArray.valueAt(i)).W;
            if (w8cVar != null) {
                w8cVar.b = false;
                w8cVar.c = 0;
            }
            i++;
        }
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        if (this.g) {
            p84Var = new si4(p84Var, this.h);
        }
        this.q0 = p84Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw e08.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw e08.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(zm6 zm6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        w8c w8cVar = zm6Var.W;
        if (w8cVar != null) {
            w8cVar.b(zm6Var.d0, j, i, i2, i3, zm6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(zm6Var.c) || "S_TEXT/ASS".equals(zm6Var.c) || "S_TEXT/SSA".equals(zm6Var.c) || "S_TEXT/WEBVTT".equals(zm6Var.c)) {
                if (this.Z > 1) {
                    bid.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        bid.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = zm6Var.c;
                        b08 b08Var = this.o;
                        byte[] bArr = b08Var.a;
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
                                q09.c();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = b08Var.b;
                        while (true) {
                            if (i6 < b08Var.c) {
                                if (b08Var.a[i6] == 0) {
                                    b08Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        zm6Var.d0.e(b08Var.c, b08Var);
                        i5 = i2 + b08Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            b08 b08Var2 = this.r;
                            if (i7 > 1) {
                                b08Var2.K(0);
                            } else {
                                int i8 = b08Var2.c;
                                zm6Var.d0.b(b08Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        zm6Var.d0.a(j, i, i5, i3, zm6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            zm6Var.d0.a(j, i, i5, i3, zm6Var.l);
        }
        this.U = true;
    }

    public final wm6 k(int i) {
        wm6 wm6Var = this.A;
        if (wm6Var != null) {
            return wm6Var;
        }
        throw e08.a("Element " + i + " must be in an EditionEntry", null);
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
                p84 p84Var = this.q0;
                p84Var.getClass();
                p84Var.D();
                this.z = false;
                return;
            }
            if (((zm6) sparseArray.valueAt(i)).X) {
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
        p84 p84Var = this.q0;
        p84Var.getClass();
        p84Var.m0(new qc0(this.x));
        this.C = true;
    }

    public final void n(lb3 lb3Var, int i) {
        b08 b08Var = this.k;
        if (b08Var.c >= i) {
            return;
        }
        byte[] bArr = b08Var.a;
        if (bArr.length < i) {
            b08Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = b08Var.a;
        int i2 = b08Var.c;
        lb3Var.c(bArr2, i2, i - i2, false);
        b08Var.M(i);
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
            throw e08.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = xec.a;
        return xec.b0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(zm6 zm6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        ch7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!zm6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    wm6 wm6Var = (wm6) longSparseArray.valueAt(i2);
                    long j7 = wm6Var.e;
                    if (j7 == 0 || j7 == zm6Var.e) {
                        long j8 = wm6Var.b;
                        String str = xec.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = wm6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new vj1(j9, j10, wm6Var.d, wm6Var.f != null ? new zz5(wm6Var.g, wm6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    ip4 ip4Var = zm6Var.e0;
                    ip4Var.getClass();
                    hp4 a2 = ip4Var.a();
                    ch7 ch7Var = zm6Var.e0.m;
                    a2.l = ch7Var != null ? ch7Var.a((ah7[]) arrayList.toArray(new tj1[0])) : new ch7(arrayList);
                    zm6Var.e0 = new ip4(a2);
                    zm6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (zm6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(zm6Var.d);
        if (zm6Var.Z || list == null || list.isEmpty()) {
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
                xm6 xm6Var = (xm6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = xm6Var.a;
                z = z5;
                int i5 = i;
                long j17 = xm6Var.c;
                long j18 = j12;
                long j19 = xm6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    xm6 xm6Var2 = (xm6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (xm6Var2.b + xm6Var2.c) - (j19 + j17);
                    j5 = xm6Var2.a - j16;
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
                j2 = ((xm6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    ip4 ip4Var2 = zm6Var.e0;
                    ip4Var2.getClass();
                    ch7 ch7Var2 = ip4Var2.m;
                    bub bubVar = new bub(j2);
                    if (ch7Var2 == null) {
                        z2 = true;
                        ah7[] ah7VarArr = new ah7[1];
                        ah7VarArr[r29] = bubVar;
                        a = new ch7(ah7VarArr);
                    } else {
                        z2 = true;
                        ah7[] ah7VarArr2 = new ah7[1];
                        ah7VarArr2[r29] = bubVar;
                        a = ch7Var2.a(ah7VarArr2);
                    }
                    hp4 a3 = zm6Var.e0.a();
                    a3.l = a;
                    zm6Var.e0 = new ip4(a3);
                    zm6Var.Z = z2;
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
    public final int r(lb3 lb3Var, zm6 zm6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(zm6Var.c)) {
            s(lb3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(zm6Var.c) || "S_TEXT/SSA".equals(zm6Var.c)) {
            s(lb3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(zm6Var.c)) {
            s(lb3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (zm6Var.X) {
            zm6Var.e0.getClass();
            ip4 h = p6d.h(lb3Var, i, zm6Var.e0);
            zm6Var.e0 = h;
            zm6Var.d0.g(h);
            zm6Var.X = false;
            l();
        }
        o4c o4cVar = zm6Var.d0;
        boolean z2 = this.k0;
        b08 b08Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = zm6Var.j;
            b08 b08Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    lb3Var.c(b08Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = b08Var2.a[0];
                    if ((b & 128) == 128) {
                        throw e08.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        b08 b08Var3 = this.p;
                        lb3Var.c(b08Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        b08Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        b08Var2.N(0);
                        o4cVar.b(b08Var2, 1, 1);
                        this.i0++;
                        b08Var3.N(0);
                        o4cVar.b(b08Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            lb3Var.c(b08Var2.a, 0, 1, false);
                            this.h0++;
                            b08Var2.N(0);
                            this.n0 = b08Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        b08Var2.K(i7);
                        lb3Var.c(b08Var2.a, 0, i7, false);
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
                            int E = b08Var2.E();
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
                        b08 b08Var4 = this.q;
                        b08Var4.L(i8, array);
                        o4cVar.b(b08Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = zm6Var.k;
                if (bArr != null) {
                    b08Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(zm6Var.c) ? z : zm6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (b08Var.c + i) - this.h0;
                b08Var2.K(4);
                byte[] bArr2 = b08Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & ep7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & ep7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & ep7.d4);
                bArr2[3] = (byte) (i16 & ep7.d4);
                o4cVar.b(b08Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + b08Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(zm6Var.c) && !"V_MPEGH/ISO/HEVC".equals(zm6Var.c)) {
            if (zm6Var.W != null) {
                yye.p(b08Var.c == 0);
                zm6Var.W.c(lb3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = b08Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    o4cVar.e(f2, b08Var);
                } else {
                    f2 = o4cVar.f(lb3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            b08 b08Var5 = this.j;
            byte[] bArr3 = b08Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = zm6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, b08Var.a());
                    lb3Var.c(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        b08Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    b08Var5.N(0);
                    this.j0 = b08Var5.E();
                    b08 b08Var6 = this.i;
                    b08Var6.N(0);
                    o4cVar.e(4, b08Var6);
                    this.i0 += 4;
                } else {
                    int a2 = b08Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        o4cVar.e(f, b08Var);
                    } else {
                        f = o4cVar.f(lb3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(zm6Var.c)) {
            b08 b08Var7 = this.l;
            b08Var7.N(0);
            o4cVar.e(4, b08Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(lb3 lb3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        b08 b08Var = this.o;
        byte[] bArr2 = b08Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            b08Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        lb3Var.c(b08Var.a, bArr.length, i, false);
        b08Var.N(0);
        b08Var.M(length);
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
