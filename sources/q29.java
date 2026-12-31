// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class q29 implements w94 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public jm4 i;
    public y94 j;
    public boolean k;
    public final yze a = new yze(0);
    public final h48 c = new h48(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final o29 d = new o29((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // w94
    public final int b(x94 x94Var, d31 d31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        hx3 hx3Var;
        o29 o29Var = this.d;
        yze yzeVar = o29Var.b;
        this.j.getClass();
        long j3 = ((ec3) x94Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !o29Var.d) {
            h48 h48Var = o29Var.c;
            if (!o29Var.f) {
                ec3 ec3Var = (ec3) x94Var;
                long j5 = ec3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (ec3Var.d != j6) {
                    d31Var.a = j6;
                    return 1;
                }
                h48Var.K(min);
                ec3Var.f = 0;
                ec3Var.f(h48Var.a, 0, min, false);
                int i = h48Var.b;
                int i2 = h48Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (o29.b(i2, h48Var.a) == 442) {
                        h48Var.N(i2 + 4);
                        long c = o29.c(h48Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                o29Var.h = j4;
                o29Var.f = true;
                return 0;
            }
            if (o29Var.h == -9223372036854775807L) {
                o29Var.a((ec3) x94Var);
                return 0;
            }
            if (o29Var.e) {
                long j7 = o29Var.g;
                if (j7 == -9223372036854775807L) {
                    o29Var.a((ec3) x94Var);
                    return 0;
                }
                o29Var.i = yzeVar.c(o29Var.h) - yzeVar.b(j7);
                o29Var.a((ec3) x94Var);
                return 0;
            }
            ec3 ec3Var2 = (ec3) x94Var;
            int min2 = (int) Math.min(20000L, ec3Var2.c);
            if (ec3Var2.d != 0) {
                d31Var.a = 0L;
                return 1;
            }
            h48Var.K(min2);
            ec3Var2.f = 0;
            ec3Var2.f(h48Var.a, 0, min2, false);
            int i3 = h48Var.b;
            int i4 = h48Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (o29.b(i3, h48Var.a) == 442) {
                    h48Var.N(i3 + 4);
                    long c2 = o29.c(h48Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            o29Var.g = j4;
            o29Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = o29Var.i;
            if (j8 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                jm4 jm4Var = new jm4(new jri((byte) 14), new nw3(yzeVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = jm4Var;
                this.j.S1(jm4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.S1(new ke0(j8));
            }
        }
        jm4 jm4Var2 = this.i;
        if (jm4Var2 != null && jm4Var2.c != null) {
            return jm4Var2.a((ec3) x94Var, d31Var);
        }
        ec3 ec3Var3 = (ec3) x94Var;
        ec3Var3.f = r2;
        long i5 = j3 != -1 ? j3 - ec3Var3.i() : -1L;
        if (i5 != -1 && i5 < 4) {
            g();
            return -1;
        }
        h48 h48Var2 = this.c;
        if (!ec3Var3.f(h48Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        h48Var2.N(r2);
        int m = h48Var2.m();
        if (m == 441) {
            g();
            return -1;
        }
        if (m == 442) {
            ec3Var3.f(h48Var2.a, r2, 10, r2);
            h48Var2.N(9);
            ec3Var3.j((h48Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m == 443) {
            ec3Var3.f(h48Var2.a, r2, 2, r2);
            h48Var2.N(r2);
            ec3Var3.j(h48Var2.H() + 6, r2);
            return r2;
        }
        if (((m & (-256)) >> 8) != r3) {
            ec3Var3.j(r3, r2);
            return r2;
        }
        int i6 = m & ws7.d4;
        SparseArray sparseArray = this.b;
        p29 p29Var = (p29) sparseArray.get(i6);
        if (!this.e) {
            if (p29Var == null) {
                if (i6 == 189) {
                    hx3Var = new i4("video/mp2p");
                    this.f = r3;
                    this.h = ec3Var3.d;
                } else if ((m & ws7.A3) == 192) {
                    hx3Var = new pl7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = ec3Var3.d;
                } else if ((m & 240) == 224) {
                    hx3Var = new nh5(null, "video/mp2p");
                    this.g = r3;
                    this.h = ec3Var3.d;
                } else {
                    hx3Var = null;
                }
                if (hx3Var != null) {
                    hx3Var.h(this.j, new mdf(i6, 256));
                    p29Var = new p29(hx3Var, this.a);
                    sparseArray.put(i6, p29Var);
                }
            }
            if (ec3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.O0();
            }
        }
        ec3Var3.f(h48Var2.a, r2, 2, r2);
        h48Var2.N(r2);
        int H = h48Var2.H() + 6;
        if (p29Var == null) {
            ec3Var3.j(H, r2);
            return r2;
        }
        h48Var2.K(H);
        ec3Var3.e(h48Var2.a, r2, H, r2);
        h48Var2.N(6);
        hx3 hx3Var2 = p29Var.a;
        af1 af1Var = p29Var.c;
        h48Var2.k(r2, 3, af1Var.b);
        af1Var.l(r2);
        af1Var.n(8);
        p29Var.d = af1Var.e();
        p29Var.e = af1Var.e();
        af1Var.n(6);
        h48Var2.k(r2, af1Var.f(8), af1Var.b);
        af1Var.l(r2);
        yze yzeVar2 = p29Var.b;
        if (p29Var.d) {
            af1Var.n(4);
            af1Var.n(r3);
            af1Var.n(r3);
            long f = (af1Var.f(3) << 30) | (af1Var.f(15) << 15) | af1Var.f(15);
            af1Var.n(r3);
            if (!p29Var.f && p29Var.e) {
                af1Var.n(4);
                af1Var.n(r3);
                af1Var.n(r3);
                af1Var.n(r3);
                yzeVar2.b((af1Var.f(3) << 30) | (af1Var.f(15) << 15) | af1Var.f(15));
                p29Var.f = r3;
            }
            j2 = yzeVar2.b(f);
        } else {
            j2 = j;
        }
        hx3Var2.g(4, j2);
        hx3Var2.c(h48Var2);
        hx3Var2.e();
        h48Var2.M(h48Var2.a.length);
        return r2;
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        byte[] bArr = new byte[14];
        ec3 ec3Var = (ec3) x94Var;
        ec3Var.f(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            ec3Var.a(bArr[13] & 7, false);
            ec3Var.f(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // w94
    public final void d(long j, long j2) {
        yze yzeVar = this.a;
        boolean z = yzeVar.e() == -9223372036854775807L;
        if (!z) {
            long d = yzeVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            yzeVar.g(j2);
        }
        jm4 jm4Var = this.i;
        if (jm4Var != null) {
            jm4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            p29 p29Var = (p29) sparseArray.valueAt(i);
            p29Var.f = false;
            p29Var.a.d();
            i++;
        }
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.j = y94Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((p29) sparseArray.valueAt(i)).a.f();
            i++;
        }
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
