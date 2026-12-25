// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k05 {
    public final llc a;
    public mlc d;
    public ji3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public gx4 l;
    public gx4 m;
    public boolean n;
    public final glc b = new glc();
    public final yd8 c = new yd8();
    public final yd8 j = new yd8(1);
    public final yd8 k = new yd8();

    public k05(llc llcVar, mlc mlcVar, ji3 ji3Var, gx4 gx4Var) {
        this.a = llcVar;
        this.d = mlcVar;
        this.e = ji3Var;
        this.m = gx4Var;
        if (mqd.e(gx4Var.t)) {
            this.l = gx4Var;
        }
        this.d = mlcVar;
        this.e = ji3Var;
        if (this.l == null) {
            llcVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final flc b() {
        if (this.n) {
            glc glcVar = this.b;
            ji3 ji3Var = glcVar.a;
            String str = swc.a;
            int i = ji3Var.a;
            flc flcVar = glcVar.m;
            if (flcVar == null) {
                flc[] flcVarArr = this.d.a.n;
                flcVar = flcVarArr == null ? null : flcVarArr[i];
            }
            if (flcVar != null && flcVar.a) {
                return flcVar;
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
        yd8 yd8Var;
        flc b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        glc glcVar = this.b;
        if (i3 != 0) {
            yd8Var = glcVar.n;
        } else {
            byte[] bArr = b.e;
            String str = swc.a;
            int length = bArr.length;
            yd8 yd8Var2 = this.k;
            yd8Var2.L(length, bArr);
            i3 = bArr.length;
            yd8Var = yd8Var2;
        }
        boolean z = glcVar.k && glcVar.l[this.f];
        boolean z2 = z || i2 != 0;
        yd8 yd8Var3 = this.j;
        yd8Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        yd8Var3.N(0);
        llc llcVar = this.a;
        llcVar.b(yd8Var3, 1, 1);
        llcVar.b(yd8Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        yd8 yd8Var4 = this.c;
        if (!z) {
            yd8Var4.K(8);
            byte[] bArr2 = yd8Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & v28.d4);
            bArr2[4] = (byte) ((i >> 24) & v28.d4);
            bArr2[5] = (byte) ((i >> 16) & v28.d4);
            bArr2[6] = (byte) ((i >> 8) & v28.d4);
            bArr2[7] = (byte) (i & v28.d4);
            llcVar.b(yd8Var4, 8, 1);
            return i3 + 9;
        }
        yd8 yd8Var5 = glcVar.n;
        int H = yd8Var5.H();
        yd8Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            yd8Var4.K(i4);
            byte[] bArr3 = yd8Var4.a;
            yd8Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & v28.d4);
            bArr3[3] = (byte) (i5 & v28.d4);
        } else {
            yd8Var4 = yd8Var5;
        }
        llcVar.b(yd8Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        glc glcVar = this.b;
        glcVar.d = 0;
        glcVar.p = 0L;
        glcVar.q = false;
        glcVar.k = false;
        glcVar.o = false;
        glcVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
