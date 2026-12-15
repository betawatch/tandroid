// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fv4 {
    public final fcc a;
    public gcc d;
    public lf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public is4 l;
    public is4 m;
    public boolean n;
    public final acc b = new acc();
    public final t68 c = new t68();
    public final t68 j = new t68(1);
    public final t68 k = new t68();

    public fv4(fcc fccVar, gcc gccVar, lf3 lf3Var, is4 is4Var) {
        this.a = fccVar;
        this.d = gccVar;
        this.e = lf3Var;
        this.m = is4Var;
        if (ted.e(is4Var.t)) {
            this.l = is4Var;
        }
        this.d = gccVar;
        this.e = lf3Var;
        if (this.l == null) {
            fccVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final zbc b() {
        if (this.n) {
            acc accVar = this.b;
            lf3 lf3Var = accVar.a;
            String str = pmc.a;
            int i = lf3Var.a;
            zbc zbcVar = accVar.m;
            if (zbcVar == null) {
                zbc[] zbcVarArr = this.d.a.n;
                zbcVar = zbcVarArr == null ? null : zbcVarArr[i];
            }
            if (zbcVar != null && zbcVar.a) {
                return zbcVar;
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
        t68 t68Var;
        zbc b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        acc accVar = this.b;
        if (i3 != 0) {
            t68Var = accVar.n;
        } else {
            byte[] bArr = b.e;
            String str = pmc.a;
            int length = bArr.length;
            t68 t68Var2 = this.k;
            t68Var2.L(length, bArr);
            i3 = bArr.length;
            t68Var = t68Var2;
        }
        boolean z = accVar.k && accVar.l[this.f];
        boolean z2 = z || i2 != 0;
        t68 t68Var3 = this.j;
        t68Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        t68Var3.N(0);
        fcc fccVar = this.a;
        fccVar.b(t68Var3, 1, 1);
        fccVar.b(t68Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        t68 t68Var4 = this.c;
        if (!z) {
            t68Var4.K(8);
            byte[] bArr2 = t68Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & sv7.d4);
            bArr2[4] = (byte) ((i >> 24) & sv7.d4);
            bArr2[5] = (byte) ((i >> 16) & sv7.d4);
            bArr2[6] = (byte) ((i >> 8) & sv7.d4);
            bArr2[7] = (byte) (i & sv7.d4);
            fccVar.b(t68Var4, 8, 1);
            return i3 + 9;
        }
        t68 t68Var5 = accVar.n;
        int H = t68Var5.H();
        t68Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            t68Var4.K(i4);
            byte[] bArr3 = t68Var4.a;
            t68Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & sv7.d4);
            bArr3[3] = (byte) (i5 & sv7.d4);
        } else {
            t68Var4 = t68Var5;
        }
        fccVar.b(t68Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        acc accVar = this.b;
        accVar.d = 0;
        accVar.p = 0L;
        accVar.q = false;
        accVar.k = false;
        accVar.o = false;
        accVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
