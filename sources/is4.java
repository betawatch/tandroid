// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class is4 {
    public final v5c a;
    public w5c d;
    public bd3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public np4 l;
    public np4 m;
    public boolean n;
    public final q5c b = new q5c();
    public final i18 c = new i18();
    public final i18 j = new i18(1);
    public final i18 k = new i18();

    public is4(v5c v5cVar, w5c w5cVar, bd3 bd3Var, np4 np4Var) {
        this.a = v5cVar;
        this.d = w5cVar;
        this.e = bd3Var;
        this.m = np4Var;
        if (h8d.e(np4Var.t)) {
            this.l = np4Var;
        }
        this.d = w5cVar;
        this.e = bd3Var;
        if (this.l == null) {
            v5cVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final p5c b() {
        if (this.n) {
            q5c q5cVar = this.b;
            bd3 bd3Var = q5cVar.a;
            String str = egc.a;
            int i = bd3Var.a;
            p5c p5cVar = q5cVar.m;
            if (p5cVar == null) {
                p5c[] p5cVarArr = this.d.a.n;
                p5cVar = p5cVarArr == null ? null : p5cVarArr[i];
            }
            if (p5cVar != null && p5cVar.a) {
                return p5cVar;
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
        i18 i18Var;
        p5c b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        q5c q5cVar = this.b;
        if (i3 != 0) {
            i18Var = q5cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = egc.a;
            int length = bArr.length;
            i18 i18Var2 = this.k;
            i18Var2.L(length, bArr);
            i3 = bArr.length;
            i18Var = i18Var2;
        }
        boolean z = q5cVar.k && q5cVar.l[this.f];
        boolean z2 = z || i2 != 0;
        i18 i18Var3 = this.j;
        i18Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        i18Var3.N(0);
        v5c v5cVar = this.a;
        v5cVar.b(i18Var3, 1, 1);
        v5cVar.b(i18Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        i18 i18Var4 = this.c;
        if (!z) {
            i18Var4.K(8);
            byte[] bArr2 = i18Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & lq7.d4);
            bArr2[4] = (byte) ((i >> 24) & lq7.d4);
            bArr2[5] = (byte) ((i >> 16) & lq7.d4);
            bArr2[6] = (byte) ((i >> 8) & lq7.d4);
            bArr2[7] = (byte) (i & lq7.d4);
            v5cVar.b(i18Var4, 8, 1);
            return i3 + 9;
        }
        i18 i18Var5 = q5cVar.n;
        int H = i18Var5.H();
        i18Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            i18Var4.K(i4);
            byte[] bArr3 = i18Var4.a;
            i18Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & lq7.d4);
            bArr3[3] = (byte) (i5 & lq7.d4);
        } else {
            i18Var4 = i18Var5;
        }
        v5cVar.b(i18Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        q5c q5cVar = this.b;
        q5cVar.d = 0;
        q5cVar.p = 0L;
        q5cVar.q = false;
        q5cVar.k = false;
        q5cVar.o = false;
        q5cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
