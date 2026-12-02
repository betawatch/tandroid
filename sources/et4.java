// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class et4 {
    public final c7c a;
    public d7c d;
    public vd3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public jq4 l;
    public jq4 m;
    public boolean n;
    public final x6c b = new x6c();
    public final n28 c = new n28();
    public final n28 j = new n28(1);
    public final n28 k = new n28();

    public et4(c7c c7cVar, d7c d7cVar, vd3 vd3Var, jq4 jq4Var) {
        this.a = c7cVar;
        this.d = d7cVar;
        this.e = vd3Var;
        this.m = jq4Var;
        if (l9d.e(jq4Var.t)) {
            this.l = jq4Var;
        }
        this.d = d7cVar;
        this.e = vd3Var;
        if (this.l == null) {
            c7cVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final w6c b() {
        if (this.n) {
            x6c x6cVar = this.b;
            vd3 vd3Var = x6cVar.a;
            String str = mhc.a;
            int i = vd3Var.a;
            w6c w6cVar = x6cVar.m;
            if (w6cVar == null) {
                w6c[] w6cVarArr = this.d.a.n;
                w6cVar = w6cVarArr == null ? null : w6cVarArr[i];
            }
            if (w6cVar != null && w6cVar.a) {
                return w6cVar;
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
        n28 n28Var;
        w6c b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        x6c x6cVar = this.b;
        if (i3 != 0) {
            n28Var = x6cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = mhc.a;
            int length = bArr.length;
            n28 n28Var2 = this.k;
            n28Var2.L(length, bArr);
            i3 = bArr.length;
            n28Var = n28Var2;
        }
        boolean z = x6cVar.k && x6cVar.l[this.f];
        boolean z2 = z || i2 != 0;
        n28 n28Var3 = this.j;
        n28Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        n28Var3.N(0);
        c7c c7cVar = this.a;
        c7cVar.b(n28Var3, 1, 1);
        c7cVar.b(n28Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        n28 n28Var4 = this.c;
        if (!z) {
            n28Var4.K(8);
            byte[] bArr2 = n28Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & or7.d4);
            bArr2[4] = (byte) ((i >> 24) & or7.d4);
            bArr2[5] = (byte) ((i >> 16) & or7.d4);
            bArr2[6] = (byte) ((i >> 8) & or7.d4);
            bArr2[7] = (byte) (i & or7.d4);
            c7cVar.b(n28Var4, 8, 1);
            return i3 + 9;
        }
        n28 n28Var5 = x6cVar.n;
        int H = n28Var5.H();
        n28Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            n28Var4.K(i4);
            byte[] bArr3 = n28Var4.a;
            n28Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & or7.d4);
            bArr3[3] = (byte) (i5 & or7.d4);
        } else {
            n28Var4 = n28Var5;
        }
        c7cVar.b(n28Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        x6c x6cVar = this.b;
        x6cVar.d = 0;
        x6cVar.p = 0L;
        x6cVar.q = false;
        x6cVar.k = false;
        x6cVar.o = false;
        x6cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
