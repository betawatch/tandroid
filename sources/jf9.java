// default package

import android.util.SparseArray;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jf9 implements tf4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public zs4 i;
    public vf4 j;
    public boolean k;
    public final udc a = new udc(0);
    public final ye8 c = new ye8(TLObject.FLAG_12);
    public final SparseArray b = new SparseArray();
    public final hf9 d = new hf9((byte) 0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // tf4
    public final int b(uf4 uf4Var, w41 w41Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        e24 e24Var;
        hf9 hf9Var = this.d;
        udc udcVar = hf9Var.b;
        this.j.getClass();
        long j3 = ((xg3) uf4Var).c;
        long j4 = -9223372036854775807L;
        if (j3 != -1 && !hf9Var.d) {
            ye8 ye8Var = hf9Var.c;
            if (!hf9Var.f) {
                xg3 xg3Var = (xg3) uf4Var;
                long j5 = xg3Var.c;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (xg3Var.d != j6) {
                    w41Var.a = j6;
                    return 1;
                }
                ye8Var.K(min);
                xg3Var.f = 0;
                xg3Var.h(ye8Var.a, 0, min, false);
                int i = ye8Var.b;
                int i2 = ye8Var.c - 4;
                while (true) {
                    if (i2 < i) {
                        break;
                    }
                    if (hf9.b(i2, ye8Var.a) == 442) {
                        ye8Var.N(i2 + 4);
                        long c = hf9.c(ye8Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i2--;
                }
                hf9Var.h = j4;
                hf9Var.f = true;
                return 0;
            }
            if (hf9Var.h == -9223372036854775807L) {
                hf9Var.a((xg3) uf4Var);
                return 0;
            }
            if (hf9Var.e) {
                long j7 = hf9Var.g;
                if (j7 == -9223372036854775807L) {
                    hf9Var.a((xg3) uf4Var);
                    return 0;
                }
                hf9Var.i = udcVar.c(hf9Var.h) - udcVar.b(j7);
                hf9Var.a((xg3) uf4Var);
                return 0;
            }
            xg3 xg3Var2 = (xg3) uf4Var;
            int min2 = (int) Math.min(20000L, xg3Var2.c);
            if (xg3Var2.d != 0) {
                w41Var.a = 0L;
                return 1;
            }
            ye8Var.K(min2);
            xg3Var2.f = 0;
            xg3Var2.h(ye8Var.a, 0, min2, false);
            int i3 = ye8Var.b;
            int i4 = ye8Var.c;
            while (true) {
                if (i3 >= i4 - 3) {
                    break;
                }
                if (hf9.b(i3, ye8Var.a) == 442) {
                    ye8Var.N(i3 + 4);
                    long c2 = hf9.c(ye8Var);
                    if (c2 != -9223372036854775807L) {
                        j4 = c2;
                        break;
                    }
                }
                i3++;
            }
            hf9Var.g = j4;
            hf9Var.e = true;
            return 0;
        }
        if (this.k) {
            j = 0;
            r3 = 1;
            r2 = 0;
        } else {
            this.k = true;
            long j8 = hf9Var.i;
            if (j8 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                zs4 zs4Var = new zs4(new q6g((byte) 14), new aj4(udcVar), j8, 1 + j8, 0L, j3, 188L, 1000);
                this.i = zs4Var;
                this.j.A1(zs4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.A1(new kf0(j8));
            }
        }
        zs4 zs4Var2 = this.i;
        if (zs4Var2 != null && zs4Var2.c != null) {
            return zs4Var2.a((xg3) uf4Var, w41Var);
        }
        xg3 xg3Var3 = (xg3) uf4Var;
        xg3Var3.f = r2;
        long m = j3 != -1 ? j3 - xg3Var3.m() : -1L;
        if (m != -1 && m < 4) {
            g();
            return -1;
        }
        ye8 ye8Var2 = this.c;
        if (!xg3Var3.h(ye8Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        ye8Var2.N(r2);
        int m2 = ye8Var2.m();
        if (m2 == 441) {
            g();
            return -1;
        }
        if (m2 == 442) {
            xg3Var3.h(ye8Var2.a, r2, 10, r2);
            ye8Var2.N(9);
            xg3Var3.i((ye8Var2.A() & 7) + 14, r2);
            return r2;
        }
        if (m2 == 443) {
            xg3Var3.h(ye8Var2.a, r2, 2, r2);
            ye8Var2.N(r2);
            xg3Var3.i(ye8Var2.H() + 6, r2);
            return r2;
        }
        if (((m2 & (-256)) >> 8) != r3) {
            xg3Var3.i(r3, r2);
            return r2;
        }
        int i5 = m2 & j38.d4;
        SparseArray sparseArray = this.b;
        if9 if9Var = (if9) sparseArray.get(i5);
        if (!this.e) {
            if (if9Var == null) {
                if (i5 == 189) {
                    e24Var = new g4("video/mp2p");
                    this.f = r3;
                    this.h = xg3Var3.d;
                } else if ((m2 & j38.A3) == 192) {
                    e24Var = new yv7(null, r2, "video/mp2p");
                    this.f = r3;
                    this.h = xg3Var3.d;
                } else if ((m2 & 240) == 224) {
                    e24Var = new kq5(null, "video/mp2p");
                    this.g = r3;
                    this.h = xg3Var3.d;
                } else {
                    e24Var = null;
                }
                if (e24Var != null) {
                    e24Var.g(this.j, new rrc(i5, 256));
                    if9Var = new if9(e24Var, this.a);
                    sparseArray.put(i5, if9Var);
                }
            }
            if (xg3Var3.d > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r3;
                this.j.a0();
            }
        }
        xg3Var3.h(ye8Var2.a, r2, 2, r2);
        ye8Var2.N(r2);
        int H = ye8Var2.H() + 6;
        if (if9Var == null) {
            xg3Var3.i(H, r2);
            return r2;
        }
        ye8Var2.K(H);
        xg3Var3.f(ye8Var2.a, r2, H, r2);
        ye8Var2.N(6);
        e24 e24Var2 = if9Var.a;
        dh1 dh1Var = if9Var.c;
        ye8Var2.k(r2, 3, dh1Var.b);
        dh1Var.l(r2);
        dh1Var.n(8);
        if9Var.d = dh1Var.e();
        if9Var.e = dh1Var.e();
        dh1Var.n(6);
        ye8Var2.k(r2, dh1Var.f(8), dh1Var.b);
        dh1Var.l(r2);
        udc udcVar2 = if9Var.b;
        if (if9Var.d) {
            dh1Var.n(4);
            dh1Var.n(r3);
            dh1Var.n(r3);
            long f = (dh1Var.f(3) << 30) | (dh1Var.f(15) << 15) | dh1Var.f(15);
            dh1Var.n(r3);
            if (!if9Var.f && if9Var.e) {
                dh1Var.n(4);
                dh1Var.n(r3);
                dh1Var.n(r3);
                dh1Var.n(r3);
                udcVar2.b((dh1Var.f(3) << 30) | (dh1Var.f(15) << 15) | dh1Var.f(15));
                if9Var.f = r3;
            }
            j2 = udcVar2.b(f);
        } else {
            j2 = j;
        }
        e24Var2.f(4, j2);
        e24Var2.a(ye8Var2);
        e24Var2.d();
        ye8Var2.M(ye8Var2.a.length);
        return r2;
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        byte[] bArr = new byte[14];
        xg3 xg3Var = (xg3) uf4Var;
        xg3Var.h(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            xg3Var.a(bArr[13] & 7, false);
            xg3Var.h(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // tf4
    public final void d(long j, long j2) {
        udc udcVar = this.a;
        boolean z = udcVar.e() == -9223372036854775807L;
        if (!z) {
            long d = udcVar.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            udcVar.g(j2);
        }
        zs4 zs4Var = this.i;
        if (zs4Var != null) {
            zs4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            if9 if9Var = (if9) sparseArray.valueAt(i);
            if9Var.f = false;
            if9Var.a.c();
            i++;
        }
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.j = vf4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((if9) sparseArray.valueAt(i)).a.e();
            i++;
        }
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
