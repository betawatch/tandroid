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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qs6 implements wb4 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public ms6 A;
    public ps6 B;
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
    public final id3 a;
    public int[] a0;
    public final q8f b;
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
    public final vmb h;
    public int h0;
    public final z68 i;
    public int i0;
    public final z68 j;
    public int j0;
    public final z68 k;
    public boolean k0;
    public final z68 l;
    public boolean l0;
    public final z68 m;
    public boolean m0;
    public final z68 n;
    public short n0;
    public final z68 o;
    public byte o0;
    public final z68 p;
    public boolean p0;
    public final z68 q;
    public yb4 q0;
    public final z68 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = t7f.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        mq1.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        mq1.p(yv7.J2, hashMap, "htc_video_rotA-180", yv7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public qs6(vmb vmbVar, int i) {
        id3 id3Var = new id3();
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
        this.a = id3Var;
        id3Var.d = new mk4(this);
        this.h = vmbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new q8f();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new z68(4);
        this.l = new z68(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new z68(4);
        this.i = new z68(aeg.a);
        this.j = new z68(4);
        this.n = new z68();
        this.o = new z68();
        this.p = new z68(8);
        this.q = new z68();
        this.r = new z68();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        evh.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = t7f.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // wb4
    public final int b(xb4 xb4Var, o31 o31Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            sd3 sd3Var = (sd3) xb4Var;
            boolean a = this.a.a(sd3Var);
            if (a) {
                long j = sd3Var.d;
                if (this.Q) {
                    this.R = j;
                    o31Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        o31Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((sd3) xb4Var).d;
                if (this.M) {
                    this.O = j3;
                    o31Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        o31Var.a = j4;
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
            ps6 ps6Var = (ps6) sparseArray.valueAt(i);
            ps6Var.d0.getClass();
            j1f j1fVar = ps6Var.W;
            if (j1fVar != null) {
                j1fVar.a(ps6Var.d0, ps6Var.l);
            }
            i++;
        }
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        ne neVar = new ne((byte) 15);
        z68 z68Var = (z68) neVar.c;
        sd3 sd3Var = (sd3) xb4Var;
        long j = sd3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        sd3Var.i(z68Var.a, 0, 4, false);
        long C = z68Var.C();
        neVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = neVar.b + 1;
                neVar.b = i2;
                if (i2 == i) {
                    break;
                }
                sd3Var.i(z68Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (z68Var.a[0] & 255);
            } else {
                long R = neVar.R(sd3Var);
                long j3 = neVar.b;
                if (R != Long.MIN_VALUE && (j == -1 || j3 + R < j)) {
                    while (true) {
                        long j4 = neVar.b;
                        long j5 = j3 + R;
                        if (j4 < j5) {
                            if (neVar.R(sd3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long R2 = neVar.R(sd3Var);
                            if (R2 < 0 || R2 > 2147483647L) {
                                break;
                            }
                            if (R2 != 0) {
                                int i3 = (int) R2;
                                sd3Var.a(i3, false);
                                neVar.b += i3;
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

    @Override // wb4
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        id3 id3Var = this.a;
        id3Var.e = (byte) 0;
        id3Var.b.clear();
        q8f q8fVar = id3Var.c;
        q8fVar.a = false;
        q8fVar.b = 0;
        q8f q8fVar2 = this.b;
        q8fVar2.a = false;
        q8fVar2.b = 0;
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
            j1f j1fVar = ((ps6) sparseArray.valueAt(i)).W;
            if (j1fVar != null) {
                j1fVar.b = false;
                j1fVar.c = 0;
            }
            i++;
        }
    }

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        if (this.g) {
            yb4Var = new sm4(yb4Var, this.h);
        }
        this.q0 = yb4Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw c78.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw c78.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(ps6 ps6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        j1f j1fVar = ps6Var.W;
        if (j1fVar != null) {
            j1fVar.b(ps6Var.d0, j, i, i2, i3, ps6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(ps6Var.c) || "S_TEXT/ASS".equals(ps6Var.c) || "S_TEXT/SSA".equals(ps6Var.c) || "S_TEXT/WEBVTT".equals(ps6Var.c)) {
                if (this.Z > 1) {
                    cdg.g("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        cdg.g("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = ps6Var.c;
                        z68 z68Var = this.o;
                        byte[] bArr = z68Var.a;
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
                                q78.d();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = z68Var.b;
                        while (true) {
                            if (i6 < z68Var.c) {
                                if (z68Var.a[i6] == 0) {
                                    z68Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        ps6Var.d0.e(z68Var.c, z68Var);
                        i5 = i2 + z68Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            z68 z68Var2 = this.r;
                            if (i7 > 1) {
                                z68Var2.K(0);
                            } else {
                                int i8 = z68Var2.c;
                                ps6Var.d0.b(z68Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        ps6Var.d0.a(j, i, i5, i3, ps6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            ps6Var.d0.a(j, i, i5, i3, ps6Var.l);
        }
        this.U = true;
    }

    public final ms6 k(int i) {
        ms6 ms6Var = this.A;
        if (ms6Var != null) {
            return ms6Var;
        }
        throw c78.a("Element " + i + " must be in an EditionEntry", null);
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
                yb4 yb4Var = this.q0;
                yb4Var.getClass();
                yb4Var.n0();
                this.z = false;
                return;
            }
            if (((ps6) sparseArray.valueAt(i)).X) {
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
        yb4 yb4Var = this.q0;
        yb4Var.getClass();
        yb4Var.Z0(new pe0(this.x));
        this.C = true;
    }

    public final void n(sd3 sd3Var, int i) {
        z68 z68Var = this.k;
        if (z68Var.c >= i) {
            return;
        }
        byte[] bArr = z68Var.a;
        if (bArr.length < i) {
            z68Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = z68Var.a;
        int i2 = z68Var.c;
        sd3Var.g(bArr2, i2, i - i2, false);
        z68Var.M(i);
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
            throw c78.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = t7f.a;
        return t7f.g0(j, j2, 1000L, RoundingMode.DOWN);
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
    public final void q(ps6 ps6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        jm7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!ps6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    ms6 ms6Var = (ms6) longSparseArray.valueAt(i2);
                    long j7 = ms6Var.e;
                    if (j7 == 0 || j7 == ps6Var.e) {
                        long j8 = ms6Var.b;
                        String str = t7f.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = ms6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new il1(j9, j10, ms6Var.d, ms6Var.f != null ? new u56(ms6Var.g, ms6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    dt4 dt4Var = ps6Var.e0;
                    dt4Var.getClass();
                    ct4 a2 = dt4Var.a();
                    jm7 jm7Var = ps6Var.e0.m;
                    a2.l = jm7Var != null ? jm7Var.a((hm7[]) arrayList.toArray(new gl1[0])) : new jm7(arrayList);
                    ps6Var.e0 = new dt4(a2);
                    ps6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (ps6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(ps6Var.d);
        if (ps6Var.Z || list == null || list.isEmpty()) {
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
                ns6 ns6Var = (ns6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = ns6Var.a;
                z = z5;
                int i5 = i;
                long j17 = ns6Var.c;
                long j18 = j12;
                long j19 = ns6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    ns6 ns6Var2 = (ns6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (ns6Var2.b + ns6Var2.c) - (j19 + j17);
                    j5 = ns6Var2.a - j16;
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
                j2 = ((ns6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    dt4 dt4Var2 = ps6Var.e0;
                    dt4Var2.getClass();
                    jm7 jm7Var2 = dt4Var2.m;
                    mme mmeVar = new mme(j2);
                    if (jm7Var2 == null) {
                        z2 = true;
                        hm7[] hm7VarArr = new hm7[1];
                        hm7VarArr[r29] = mmeVar;
                        a = new jm7(hm7VarArr);
                    } else {
                        z2 = true;
                        hm7[] hm7VarArr2 = new hm7[1];
                        hm7VarArr2[r29] = mmeVar;
                        a = jm7Var2.a(hm7VarArr2);
                    }
                    ct4 a3 = ps6Var.e0.a();
                    a3.l = a;
                    ps6Var.e0 = new dt4(a3);
                    ps6Var.Z = z2;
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
    public final int r(sd3 sd3Var, ps6 ps6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(ps6Var.c)) {
            s(sd3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(ps6Var.c) || "S_TEXT/SSA".equals(ps6Var.c)) {
            s(sd3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(ps6Var.c)) {
            s(sd3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (ps6Var.X) {
            ps6Var.e0.getClass();
            dt4 h = bbg.h(sd3Var, i, ps6Var.e0);
            ps6Var.e0 = h;
            ps6Var.d0.g(h);
            ps6Var.X = false;
            l();
        }
        axe axeVar = ps6Var.d0;
        boolean z2 = this.k0;
        z68 z68Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = ps6Var.j;
            z68 z68Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    sd3Var.g(z68Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = z68Var2.a[0];
                    if ((b & 128) == 128) {
                        throw c78.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        z68 z68Var3 = this.p;
                        sd3Var.g(z68Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        z68Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        z68Var2.N(0);
                        axeVar.b(z68Var2, 1, 1);
                        this.i0++;
                        z68Var3.N(0);
                        axeVar.b(z68Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            sd3Var.g(z68Var2.a, 0, 1, false);
                            this.h0++;
                            z68Var2.N(0);
                            this.n0 = z68Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        z68Var2.K(i7);
                        sd3Var.g(z68Var2.a, 0, i7, false);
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
                            int E = z68Var2.E();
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
                        z68 z68Var4 = this.q;
                        z68Var4.L(i8, array);
                        axeVar.b(z68Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = ps6Var.k;
                if (bArr != null) {
                    z68Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(ps6Var.c) ? z : ps6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (z68Var.c + i) - this.h0;
                z68Var2.K(4);
                byte[] bArr2 = z68Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & yv7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & yv7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & yv7.d4);
                bArr2[3] = (byte) (i16 & yv7.d4);
                axeVar.b(z68Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + z68Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(ps6Var.c) && !"V_MPEGH/ISO/HEVC".equals(ps6Var.c)) {
            if (ps6Var.W != null) {
                evh.q(z68Var.c == 0);
                ps6Var.W.c(sd3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = z68Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    axeVar.e(f2, z68Var);
                } else {
                    f2 = axeVar.f(sd3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            z68 z68Var5 = this.j;
            byte[] bArr3 = z68Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = ps6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, z68Var.a());
                    sd3Var.g(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        z68Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    z68Var5.N(0);
                    this.j0 = z68Var5.E();
                    z68 z68Var6 = this.i;
                    z68Var6.N(0);
                    axeVar.e(4, z68Var6);
                    this.i0 += 4;
                } else {
                    int a2 = z68Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        axeVar.e(f, z68Var);
                    } else {
                        f = axeVar.f(sd3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(ps6Var.c)) {
            z68 z68Var7 = this.l;
            z68Var7.N(0);
            axeVar.e(4, z68Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(sd3 sd3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        z68 z68Var = this.o;
        byte[] bArr2 = z68Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            z68Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        sd3Var.g(z68Var.a, bArr.length, i, false);
        z68Var.N(0);
        z68Var.M(length);
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
