// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ev4 {
    public final dcc a;
    public ecc d;
    public lf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public hs4 l;
    public hs4 m;
    public boolean n;
    public final ybc b = new ybc();
    public final s68 c = new s68();
    public final s68 j = new s68(1);
    public final s68 k = new s68();

    public ev4(dcc dccVar, ecc eccVar, lf3 lf3Var, hs4 hs4Var) {
        this.a = dccVar;
        this.d = eccVar;
        this.e = lf3Var;
        this.m = hs4Var;
        if (red.e(hs4Var.t)) {
            this.l = hs4Var;
        }
        this.d = eccVar;
        this.e = lf3Var;
        if (this.l == null) {
            dccVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final xbc b() {
        if (this.n) {
            ybc ybcVar = this.b;
            lf3 lf3Var = ybcVar.a;
            String str = nmc.a;
            int i = lf3Var.a;
            xbc xbcVar = ybcVar.m;
            if (xbcVar == null) {
                xbc[] xbcVarArr = this.d.a.n;
                xbcVar = xbcVarArr == null ? null : xbcVarArr[i];
            }
            if (xbcVar != null && xbcVar.a) {
                return xbcVar;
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
        s68 s68Var;
        xbc b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        ybc ybcVar = this.b;
        if (i3 != 0) {
            s68Var = ybcVar.n;
        } else {
            byte[] bArr = b.e;
            String str = nmc.a;
            int length = bArr.length;
            s68 s68Var2 = this.k;
            s68Var2.L(length, bArr);
            i3 = bArr.length;
            s68Var = s68Var2;
        }
        boolean z = ybcVar.k && ybcVar.l[this.f];
        boolean z2 = z || i2 != 0;
        s68 s68Var3 = this.j;
        s68Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        s68Var3.N(0);
        dcc dccVar = this.a;
        dccVar.b(s68Var3, 1, 1);
        dccVar.b(s68Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        s68 s68Var4 = this.c;
        if (!z) {
            s68Var4.K(8);
            byte[] bArr2 = s68Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & rv7.d4);
            bArr2[4] = (byte) ((i >> 24) & rv7.d4);
            bArr2[5] = (byte) ((i >> 16) & rv7.d4);
            bArr2[6] = (byte) ((i >> 8) & rv7.d4);
            bArr2[7] = (byte) (i & rv7.d4);
            dccVar.b(s68Var4, 8, 1);
            return i3 + 9;
        }
        s68 s68Var5 = ybcVar.n;
        int H = s68Var5.H();
        s68Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            s68Var4.K(i4);
            byte[] bArr3 = s68Var4.a;
            s68Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & rv7.d4);
            bArr3[3] = (byte) (i5 & rv7.d4);
        } else {
            s68Var4 = s68Var5;
        }
        dccVar.b(s68Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        ybc ybcVar = this.b;
        ybcVar.d = 0;
        ybcVar.p = 0L;
        ybcVar.q = false;
        ybcVar.k = false;
        ybcVar.o = false;
        ybcVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
