// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ft4 {
    public final a7c a;
    public b7c d;
    public vd3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public kq4 l;
    public kq4 m;
    public boolean n;
    public final v6c b = new v6c();
    public final m28 c = new m28();
    public final m28 j = new m28(1);
    public final m28 k = new m28();

    public ft4(a7c a7cVar, b7c b7cVar, vd3 vd3Var, kq4 kq4Var) {
        this.a = a7cVar;
        this.d = b7cVar;
        this.e = vd3Var;
        this.m = kq4Var;
        if (k9d.e(kq4Var.t)) {
            this.l = kq4Var;
        }
        this.d = b7cVar;
        this.e = vd3Var;
        if (this.l == null) {
            a7cVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final u6c b() {
        if (this.n) {
            v6c v6cVar = this.b;
            vd3 vd3Var = v6cVar.a;
            String str = jhc.a;
            int i = vd3Var.a;
            u6c u6cVar = v6cVar.m;
            if (u6cVar == null) {
                u6c[] u6cVarArr = this.d.a.n;
                u6cVar = u6cVarArr == null ? null : u6cVarArr[i];
            }
            if (u6cVar != null && u6cVar.a) {
                return u6cVar;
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
        m28 m28Var;
        u6c b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        v6c v6cVar = this.b;
        if (i3 != 0) {
            m28Var = v6cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = jhc.a;
            int length = bArr.length;
            m28 m28Var2 = this.k;
            m28Var2.L(length, bArr);
            i3 = bArr.length;
            m28Var = m28Var2;
        }
        boolean z = v6cVar.k && v6cVar.l[this.f];
        boolean z2 = z || i2 != 0;
        m28 m28Var3 = this.j;
        m28Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        m28Var3.N(0);
        a7c a7cVar = this.a;
        a7cVar.b(m28Var3, 1, 1);
        a7cVar.b(m28Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        m28 m28Var4 = this.c;
        if (!z) {
            m28Var4.K(8);
            byte[] bArr2 = m28Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & nr7.d4);
            bArr2[4] = (byte) ((i >> 24) & nr7.d4);
            bArr2[5] = (byte) ((i >> 16) & nr7.d4);
            bArr2[6] = (byte) ((i >> 8) & nr7.d4);
            bArr2[7] = (byte) (i & nr7.d4);
            a7cVar.b(m28Var4, 8, 1);
            return i3 + 9;
        }
        m28 m28Var5 = v6cVar.n;
        int H = m28Var5.H();
        m28Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            m28Var4.K(i4);
            byte[] bArr3 = m28Var4.a;
            m28Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & nr7.d4);
            bArr3[3] = (byte) (i5 & nr7.d4);
        } else {
            m28Var4 = m28Var5;
        }
        a7cVar.b(m28Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        v6c v6cVar = this.b;
        v6cVar.d = 0;
        v6cVar.p = 0L;
        v6cVar.q = false;
        v6cVar.k = false;
        v6cVar.o = false;
        v6cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
