// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f05 {
    public final m4e a;
    public n4e d;
    public bi3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public bx4 l;
    public bx4 m;
    public boolean n;
    public final h4e b = new h4e();
    public final td8 c = new td8();
    public final td8 j = new td8(1);
    public final td8 k = new td8();

    public f05(m4e m4eVar, n4e n4eVar, bi3 bi3Var, bx4 bx4Var) {
        this.a = m4eVar;
        this.d = n4eVar;
        this.e = bi3Var;
        this.m = bx4Var;
        if (fjf.e(bx4Var.t)) {
            this.l = bx4Var;
        }
        this.d = n4eVar;
        this.e = bi3Var;
        if (this.l == null) {
            m4eVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final g4e b() {
        if (this.n) {
            h4e h4eVar = this.b;
            bi3 bi3Var = h4eVar.a;
            String str = ufe.a;
            int i = bi3Var.a;
            g4e g4eVar = h4eVar.m;
            if (g4eVar == null) {
                g4e[] g4eVarArr = this.d.a.n;
                g4eVar = g4eVarArr == null ? null : g4eVarArr[i];
            }
            if (g4eVar != null && g4eVar.a) {
                return g4eVar;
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
        td8 td8Var;
        g4e b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        h4e h4eVar = this.b;
        if (i3 != 0) {
            td8Var = h4eVar.n;
        } else {
            byte[] bArr = b.e;
            String str = ufe.a;
            int length = bArr.length;
            td8 td8Var2 = this.k;
            td8Var2.L(length, bArr);
            i3 = bArr.length;
            td8Var = td8Var2;
        }
        boolean z = h4eVar.k && h4eVar.l[this.f];
        boolean z2 = z || i2 != 0;
        td8 td8Var3 = this.j;
        td8Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        td8Var3.N(0);
        m4e m4eVar = this.a;
        m4eVar.b(td8Var3, 1, 1);
        m4eVar.b(td8Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        td8 td8Var4 = this.c;
        if (!z) {
            td8Var4.K(8);
            byte[] bArr2 = td8Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & q28.d4);
            bArr2[4] = (byte) ((i >> 24) & q28.d4);
            bArr2[5] = (byte) ((i >> 16) & q28.d4);
            bArr2[6] = (byte) ((i >> 8) & q28.d4);
            bArr2[7] = (byte) (i & q28.d4);
            m4eVar.b(td8Var4, 8, 1);
            return i3 + 9;
        }
        td8 td8Var5 = h4eVar.n;
        int H = td8Var5.H();
        td8Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            td8Var4.K(i4);
            byte[] bArr3 = td8Var4.a;
            td8Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & q28.d4);
            bArr3[3] = (byte) (i5 & q28.d4);
        } else {
            td8Var4 = td8Var5;
        }
        m4eVar.b(td8Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        h4e h4eVar = this.b;
        h4eVar.d = 0;
        h4eVar.p = 0L;
        h4eVar.q = false;
        h4eVar.k = false;
        h4eVar.o = false;
        h4eVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
