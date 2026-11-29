// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class is4 {
    public final y4c a;
    public z4c d;
    public xd3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public np4 l;
    public np4 m;
    public boolean n;
    public final t4c b = new t4c();
    public final n08 c = new n08();
    public final n08 j = new n08(1);
    public final n08 k = new n08();

    public is4(y4c y4cVar, z4c z4cVar, xd3 xd3Var, np4 np4Var) {
        this.a = y4cVar;
        this.d = z4cVar;
        this.e = xd3Var;
        this.m = np4Var;
        if (b7d.e(np4Var.t)) {
            this.l = np4Var;
        }
        this.d = z4cVar;
        this.e = xd3Var;
        if (this.l == null) {
            y4cVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final s4c b() {
        if (this.n) {
            t4c t4cVar = this.b;
            xd3 xd3Var = t4cVar.a;
            String str = ifc.a;
            int i = xd3Var.a;
            s4c s4cVar = t4cVar.m;
            if (s4cVar == null) {
                s4c[] s4cVarArr = this.d.a.n;
                s4cVar = s4cVarArr == null ? null : s4cVarArr[i];
            }
            if (s4cVar != null && s4cVar.a) {
                return s4cVar;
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
        n08 n08Var;
        s4c b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        t4c t4cVar = this.b;
        if (i3 != 0) {
            n08Var = t4cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = ifc.a;
            int length = bArr.length;
            n08 n08Var2 = this.k;
            n08Var2.L(length, bArr);
            i3 = bArr.length;
            n08Var = n08Var2;
        }
        boolean z = t4cVar.k && t4cVar.l[this.f];
        boolean z2 = z || i2 != 0;
        n08 n08Var3 = this.j;
        n08Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        n08Var3.N(0);
        y4c y4cVar = this.a;
        y4cVar.b(n08Var3, 1, 1);
        y4cVar.b(n08Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        n08 n08Var4 = this.c;
        if (!z) {
            n08Var4.K(8);
            byte[] bArr2 = n08Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & op7.d4);
            bArr2[4] = (byte) ((i >> 24) & op7.d4);
            bArr2[5] = (byte) ((i >> 16) & op7.d4);
            bArr2[6] = (byte) ((i >> 8) & op7.d4);
            bArr2[7] = (byte) (i & op7.d4);
            y4cVar.b(n08Var4, 8, 1);
            return i3 + 9;
        }
        n08 n08Var5 = t4cVar.n;
        int H = n08Var5.H();
        n08Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            n08Var4.K(i4);
            byte[] bArr3 = n08Var4.a;
            n08Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & op7.d4);
            bArr3[3] = (byte) (i5 & op7.d4);
        } else {
            n08Var4 = n08Var5;
        }
        y4cVar.b(n08Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        t4c t4cVar = this.b;
        t4cVar.d = 0;
        t4cVar.p = 0L;
        t4cVar.q = false;
        t4cVar.k = false;
        t4cVar.o = false;
        t4cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
