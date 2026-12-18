// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hz4 {
    public final rkc a;
    public skc d;
    public hh3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ew4 l;
    public ew4 m;
    public boolean n;
    public final mkc b = new mkc();
    public final jd8 c = new jd8();
    public final jd8 j = new jd8(1);
    public final jd8 k = new jd8();

    public hz4(rkc rkcVar, skc skcVar, hh3 hh3Var, ew4 ew4Var) {
        this.a = rkcVar;
        this.d = skcVar;
        this.e = hh3Var;
        this.m = ew4Var;
        if (oqc.f(ew4Var.t)) {
            this.l = ew4Var;
        }
        this.d = skcVar;
        this.e = hh3Var;
        if (this.l == null) {
            rkcVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final lkc b() {
        if (this.n) {
            mkc mkcVar = this.b;
            hh3 hh3Var = mkcVar.a;
            String str = ovc.a;
            int i = hh3Var.a;
            lkc lkcVar = mkcVar.m;
            if (lkcVar == null) {
                lkc[] lkcVarArr = this.d.a.n;
                lkcVar = lkcVarArr == null ? null : lkcVarArr[i];
            }
            if (lkcVar != null && lkcVar.a) {
                return lkcVar;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f++;
        if (!this.n) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.g;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int d(int i, int i2) {
        jd8 jd8Var;
        lkc b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        mkc mkcVar = this.b;
        if (i3 != 0) {
            jd8Var = mkcVar.n;
        } else {
            byte[] bArr = b.e;
            String str = ovc.a;
            int length = bArr.length;
            jd8 jd8Var2 = this.k;
            jd8Var2.L(length, bArr);
            i3 = bArr.length;
            jd8Var = jd8Var2;
        }
        boolean z = mkcVar.k && mkcVar.l[this.f];
        boolean z2 = z || i2 != 0;
        jd8 jd8Var3 = this.j;
        jd8Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        jd8Var3.N(0);
        rkc rkcVar = this.a;
        rkcVar.b(jd8Var3, 1, 1);
        rkcVar.b(jd8Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        jd8 jd8Var4 = this.c;
        if (!z) {
            jd8Var4.K(8);
            byte[] bArr2 = jd8Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & v18.d4);
            bArr2[4] = (byte) ((i >> 24) & v18.d4);
            bArr2[5] = (byte) ((i >> 16) & v18.d4);
            bArr2[6] = (byte) ((i >> 8) & v18.d4);
            bArr2[7] = (byte) (i & v18.d4);
            rkcVar.b(jd8Var4, 8, 1);
            return i3 + 9;
        }
        jd8 jd8Var5 = mkcVar.n;
        int H = jd8Var5.H();
        jd8Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            jd8Var4.K(i4);
            byte[] bArr3 = jd8Var4.a;
            jd8Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & v18.d4);
            bArr3[3] = (byte) (i5 & v18.d4);
        } else {
            jd8Var4 = jd8Var5;
        }
        rkcVar.b(jd8Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        mkc mkcVar = this.b;
        mkcVar.d = 0;
        mkcVar.p = 0L;
        mkcVar.q = false;
        mkcVar.k = false;
        mkcVar.o = false;
        mkcVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
