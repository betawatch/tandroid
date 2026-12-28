// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gw4 {
    public final axe a;
    public bxe d;
    public if3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public dt4 l;
    public dt4 m;
    public boolean n;
    public final vwe b = new vwe();
    public final z68 c = new z68();
    public final z68 j = new z68(1);
    public final z68 k = new z68();

    public gw4(axe axeVar, bxe bxeVar, if3 if3Var, dt4 dt4Var) {
        this.a = axeVar;
        this.d = bxeVar;
        this.e = if3Var;
        this.m = dt4Var;
        if (bbg.e(dt4Var.t)) {
            this.l = dt4Var;
        }
        this.d = bxeVar;
        this.e = if3Var;
        if (this.l == null) {
            axeVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final uwe b() {
        if (this.n) {
            vwe vweVar = this.b;
            if3 if3Var = vweVar.a;
            String str = t7f.a;
            int i = if3Var.a;
            uwe uweVar = vweVar.m;
            if (uweVar == null) {
                uwe[] uweVarArr = this.d.a.n;
                uweVar = uweVarArr == null ? null : uweVarArr[i];
            }
            if (uweVar != null && uweVar.a) {
                return uweVar;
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
        z68 z68Var;
        uwe b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        vwe vweVar = this.b;
        if (i3 != 0) {
            z68Var = vweVar.n;
        } else {
            byte[] bArr = b.e;
            String str = t7f.a;
            int length = bArr.length;
            z68 z68Var2 = this.k;
            z68Var2.L(length, bArr);
            i3 = bArr.length;
            z68Var = z68Var2;
        }
        boolean z = vweVar.k && vweVar.l[this.f];
        boolean z2 = z || i2 != 0;
        z68 z68Var3 = this.j;
        z68Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        z68Var3.N(0);
        axe axeVar = this.a;
        axeVar.b(z68Var3, 1, 1);
        axeVar.b(z68Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        z68 z68Var4 = this.c;
        if (!z) {
            z68Var4.K(8);
            byte[] bArr2 = z68Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & yv7.d4);
            bArr2[4] = (byte) ((i >> 24) & yv7.d4);
            bArr2[5] = (byte) ((i >> 16) & yv7.d4);
            bArr2[6] = (byte) ((i >> 8) & yv7.d4);
            bArr2[7] = (byte) (i & yv7.d4);
            axeVar.b(z68Var4, 8, 1);
            return i3 + 9;
        }
        z68 z68Var5 = vweVar.n;
        int H = z68Var5.H();
        z68Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            z68Var4.K(i4);
            byte[] bArr3 = z68Var4.a;
            z68Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & yv7.d4);
            bArr3[3] = (byte) (i5 & yv7.d4);
        } else {
            z68Var4 = z68Var5;
        }
        axeVar.b(z68Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        vwe vweVar = this.b;
        vweVar.d = 0;
        vweVar.p = 0L;
        vweVar.q = false;
        vweVar.k = false;
        vweVar.o = false;
        vweVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
