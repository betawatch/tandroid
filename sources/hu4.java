// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hu4 {
    public final j9c a;
    public k9c d;
    public oe3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public mr4 l;
    public mr4 m;
    public boolean n;
    public final e9c b = new e9c();
    public final l48 c = new l48();
    public final l48 j = new l48(1);
    public final l48 k = new l48();

    public hu4(j9c j9cVar, k9c k9cVar, oe3 oe3Var, mr4 mr4Var) {
        this.a = j9cVar;
        this.d = k9cVar;
        this.e = oe3Var;
        this.m = mr4Var;
        if (ybd.e(mr4Var.t)) {
            this.l = mr4Var;
        }
        this.d = k9cVar;
        this.e = oe3Var;
        if (this.l == null) {
            j9cVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final d9c b() {
        if (this.n) {
            e9c e9cVar = this.b;
            oe3 oe3Var = e9cVar.a;
            String str = wjc.a;
            int i = oe3Var.a;
            d9c d9cVar = e9cVar.m;
            if (d9cVar == null) {
                d9c[] d9cVarArr = this.d.a.n;
                d9cVar = d9cVarArr == null ? null : d9cVarArr[i];
            }
            if (d9cVar != null && d9cVar.a) {
                return d9cVar;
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
        l48 l48Var;
        d9c b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        e9c e9cVar = this.b;
        if (i3 != 0) {
            l48Var = e9cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = wjc.a;
            int length = bArr.length;
            l48 l48Var2 = this.k;
            l48Var2.L(length, bArr);
            i3 = bArr.length;
            l48Var = l48Var2;
        }
        boolean z = e9cVar.k && e9cVar.l[this.f];
        boolean z2 = z || i2 != 0;
        l48 l48Var3 = this.j;
        l48Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        l48Var3.N(0);
        j9c j9cVar = this.a;
        j9cVar.b(l48Var3, 1, 1);
        j9cVar.b(l48Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        l48 l48Var4 = this.c;
        if (!z) {
            l48Var4.K(8);
            byte[] bArr2 = l48Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & rt7.d4);
            bArr2[4] = (byte) ((i >> 24) & rt7.d4);
            bArr2[5] = (byte) ((i >> 16) & rt7.d4);
            bArr2[6] = (byte) ((i >> 8) & rt7.d4);
            bArr2[7] = (byte) (i & rt7.d4);
            j9cVar.b(l48Var4, 8, 1);
            return i3 + 9;
        }
        l48 l48Var5 = e9cVar.n;
        int H = l48Var5.H();
        l48Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            l48Var4.K(i4);
            byte[] bArr3 = l48Var4.a;
            l48Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & rt7.d4);
            bArr3[3] = (byte) (i5 & rt7.d4);
        } else {
            l48Var4 = l48Var5;
        }
        j9cVar.b(l48Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        e9c e9cVar = this.b;
        e9cVar.d = 0;
        e9cVar.p = 0L;
        e9cVar.q = false;
        e9cVar.k = false;
        e9cVar.o = false;
        e9cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
