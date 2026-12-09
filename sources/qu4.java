// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qu4 {
    public final jac a;
    public kac d;
    public ze3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ur4 l;
    public ur4 m;
    public boolean n;
    public final eac b = new eac();
    public final z58 c = new z58();
    public final z58 j = new z58(1);
    public final z58 k = new z58();

    public qu4(jac jacVar, kac kacVar, ze3 ze3Var, ur4 ur4Var) {
        this.a = jacVar;
        this.d = kacVar;
        this.e = ze3Var;
        this.m = ur4Var;
        if (xcd.e(ur4Var.t)) {
            this.l = ur4Var;
        }
        this.d = kacVar;
        this.e = ze3Var;
        if (this.l == null) {
            jacVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final dac b() {
        if (this.n) {
            eac eacVar = this.b;
            ze3 ze3Var = eacVar.a;
            String str = wkc.a;
            int i = ze3Var.a;
            dac dacVar = eacVar.m;
            if (dacVar == null) {
                dac[] dacVarArr = this.d.a.n;
                dacVar = dacVarArr == null ? null : dacVarArr[i];
            }
            if (dacVar != null && dacVar.a) {
                return dacVar;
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
        z58 z58Var;
        dac b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        eac eacVar = this.b;
        if (i3 != 0) {
            z58Var = eacVar.n;
        } else {
            byte[] bArr = b.e;
            String str = wkc.a;
            int length = bArr.length;
            z58 z58Var2 = this.k;
            z58Var2.L(length, bArr);
            i3 = bArr.length;
            z58Var = z58Var2;
        }
        boolean z = eacVar.k && eacVar.l[this.f];
        boolean z2 = z || i2 != 0;
        z58 z58Var3 = this.j;
        z58Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        z58Var3.N(0);
        jac jacVar = this.a;
        jacVar.b(z58Var3, 1, 1);
        jacVar.b(z58Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        z58 z58Var4 = this.c;
        if (!z) {
            z58Var4.K(8);
            byte[] bArr2 = z58Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & dv7.d4);
            bArr2[4] = (byte) ((i >> 24) & dv7.d4);
            bArr2[5] = (byte) ((i >> 16) & dv7.d4);
            bArr2[6] = (byte) ((i >> 8) & dv7.d4);
            bArr2[7] = (byte) (i & dv7.d4);
            jacVar.b(z58Var4, 8, 1);
            return i3 + 9;
        }
        z58 z58Var5 = eacVar.n;
        int H = z58Var5.H();
        z58Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            z58Var4.K(i4);
            byte[] bArr3 = z58Var4.a;
            z58Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & dv7.d4);
            bArr3[3] = (byte) (i5 & dv7.d4);
        } else {
            z58Var4 = z58Var5;
        }
        jacVar.b(z58Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        eac eacVar = this.b;
        eacVar.d = 0;
        eacVar.p = 0L;
        eacVar.q = false;
        eacVar.k = false;
        eacVar.o = false;
        eacVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
