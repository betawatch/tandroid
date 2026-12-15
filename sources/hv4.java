// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hv4 {
    public final hcc a;
    public icc d;
    public lf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public is4 l;
    public is4 m;
    public boolean n;
    public final ccc b = new ccc();
    public final v68 c = new v68();
    public final v68 j = new v68(1);
    public final v68 k = new v68();

    public hv4(hcc hccVar, icc iccVar, lf3 lf3Var, is4 is4Var) {
        this.a = hccVar;
        this.d = iccVar;
        this.e = lf3Var;
        this.m = is4Var;
        if (ved.e(is4Var.t)) {
            this.l = is4Var;
        }
        this.d = iccVar;
        this.e = lf3Var;
        if (this.l == null) {
            hccVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final bcc b() {
        if (this.n) {
            ccc cccVar = this.b;
            lf3 lf3Var = cccVar.a;
            String str = smc.a;
            int i = lf3Var.a;
            bcc bccVar = cccVar.m;
            if (bccVar == null) {
                bcc[] bccVarArr = this.d.a.n;
                bccVar = bccVarArr == null ? null : bccVarArr[i];
            }
            if (bccVar != null && bccVar.a) {
                return bccVar;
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
        v68 v68Var;
        bcc b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        ccc cccVar = this.b;
        if (i3 != 0) {
            v68Var = cccVar.n;
        } else {
            byte[] bArr = b.e;
            String str = smc.a;
            int length = bArr.length;
            v68 v68Var2 = this.k;
            v68Var2.L(length, bArr);
            i3 = bArr.length;
            v68Var = v68Var2;
        }
        boolean z = cccVar.k && cccVar.l[this.f];
        boolean z2 = z || i2 != 0;
        v68 v68Var3 = this.j;
        v68Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        v68Var3.N(0);
        hcc hccVar = this.a;
        hccVar.b(v68Var3, 1, 1);
        hccVar.b(v68Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        v68 v68Var4 = this.c;
        if (!z) {
            v68Var4.K(8);
            byte[] bArr2 = v68Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & uv7.d4);
            bArr2[4] = (byte) ((i >> 24) & uv7.d4);
            bArr2[5] = (byte) ((i >> 16) & uv7.d4);
            bArr2[6] = (byte) ((i >> 8) & uv7.d4);
            bArr2[7] = (byte) (i & uv7.d4);
            hccVar.b(v68Var4, 8, 1);
            return i3 + 9;
        }
        v68 v68Var5 = cccVar.n;
        int H = v68Var5.H();
        v68Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            v68Var4.K(i4);
            byte[] bArr3 = v68Var4.a;
            v68Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & uv7.d4);
            bArr3[3] = (byte) (i5 & uv7.d4);
        } else {
            v68Var4 = v68Var5;
        }
        hccVar.b(v68Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        ccc cccVar = this.b;
        cccVar.d = 0;
        cccVar.p = 0L;
        cccVar.q = false;
        cccVar.k = false;
        cccVar.o = false;
        cccVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
