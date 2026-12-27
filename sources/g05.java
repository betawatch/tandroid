// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class g05 {
    public final z5e a;
    public a6e d;
    public ci3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public cx4 l;
    public cx4 m;
    public boolean n;
    public final u5e b = new u5e();
    public final te8 c = new te8();
    public final te8 j = new te8(1);
    public final te8 k = new te8();

    public g05(z5e z5eVar, a6e a6eVar, ci3 ci3Var, cx4 cx4Var) {
        this.a = z5eVar;
        this.d = a6eVar;
        this.e = ci3Var;
        this.m = cx4Var;
        if (bbf.e(cx4Var.t)) {
            this.l = cx4Var;
        }
        this.d = a6eVar;
        this.e = ci3Var;
        if (this.l == null) {
            z5eVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final t5e b() {
        if (this.n) {
            u5e u5eVar = this.b;
            ci3 ci3Var = u5eVar.a;
            String str = ghe.a;
            int i = ci3Var.a;
            t5e t5eVar = u5eVar.m;
            if (t5eVar == null) {
                t5e[] t5eVarArr = this.d.a.n;
                t5eVar = t5eVarArr == null ? null : t5eVarArr[i];
            }
            if (t5eVar != null && t5eVar.a) {
                return t5eVar;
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
        te8 te8Var;
        t5e b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        u5e u5eVar = this.b;
        if (i3 != 0) {
            te8Var = u5eVar.n;
        } else {
            byte[] bArr = b.e;
            String str = ghe.a;
            int length = bArr.length;
            te8 te8Var2 = this.k;
            te8Var2.L(length, bArr);
            i3 = bArr.length;
            te8Var = te8Var2;
        }
        boolean z = u5eVar.k && u5eVar.l[this.f];
        boolean z2 = z || i2 != 0;
        te8 te8Var3 = this.j;
        te8Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        te8Var3.N(0);
        z5e z5eVar = this.a;
        z5eVar.b(te8Var3, 1, 1);
        z5eVar.b(te8Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        te8 te8Var4 = this.c;
        if (!z) {
            te8Var4.K(8);
            byte[] bArr2 = te8Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & e38.d4);
            bArr2[4] = (byte) ((i >> 24) & e38.d4);
            bArr2[5] = (byte) ((i >> 16) & e38.d4);
            bArr2[6] = (byte) ((i >> 8) & e38.d4);
            bArr2[7] = (byte) (i & e38.d4);
            z5eVar.b(te8Var4, 8, 1);
            return i3 + 9;
        }
        te8 te8Var5 = u5eVar.n;
        int H = te8Var5.H();
        te8Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            te8Var4.K(i4);
            byte[] bArr3 = te8Var4.a;
            te8Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & e38.d4);
            bArr3[3] = (byte) (i5 & e38.d4);
        } else {
            te8Var4 = te8Var5;
        }
        z5eVar.b(te8Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        u5e u5eVar = this.b;
        u5eVar.d = 0;
        u5eVar.p = 0L;
        u5eVar.q = false;
        u5eVar.k = false;
        u5eVar.o = false;
        u5eVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
