// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ou4 {
    public final dac a;
    public eac d;
    public xe3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public sr4 l;
    public sr4 m;
    public boolean n;
    public final y9c b = new y9c();
    public final o58 c = new o58();
    public final o58 j = new o58(1);
    public final o58 k = new o58();

    public ou4(dac dacVar, eac eacVar, xe3 xe3Var, sr4 sr4Var) {
        this.a = dacVar;
        this.d = eacVar;
        this.e = xe3Var;
        this.m = sr4Var;
        if (pcd.e(sr4Var.t)) {
            this.l = sr4Var;
        }
        this.d = eacVar;
        this.e = xe3Var;
        if (this.l == null) {
            dacVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final x9c b() {
        if (this.n) {
            y9c y9cVar = this.b;
            xe3 xe3Var = y9cVar.a;
            String str = nkc.a;
            int i = xe3Var.a;
            x9c x9cVar = y9cVar.m;
            if (x9cVar == null) {
                x9c[] x9cVarArr = this.d.a.n;
                x9cVar = x9cVarArr == null ? null : x9cVarArr[i];
            }
            if (x9cVar != null && x9cVar.a) {
                return x9cVar;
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
        o58 o58Var;
        x9c b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        y9c y9cVar = this.b;
        if (i3 != 0) {
            o58Var = y9cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = nkc.a;
            int length = bArr.length;
            o58 o58Var2 = this.k;
            o58Var2.L(length, bArr);
            i3 = bArr.length;
            o58Var = o58Var2;
        }
        boolean z = y9cVar.k && y9cVar.l[this.f];
        boolean z2 = z || i2 != 0;
        o58 o58Var3 = this.j;
        o58Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        o58Var3.N(0);
        dac dacVar = this.a;
        dacVar.b(o58Var3, 1, 1);
        dacVar.b(o58Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        o58 o58Var4 = this.c;
        if (!z) {
            o58Var4.K(8);
            byte[] bArr2 = o58Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & ru7.d4);
            bArr2[4] = (byte) ((i >> 24) & ru7.d4);
            bArr2[5] = (byte) ((i >> 16) & ru7.d4);
            bArr2[6] = (byte) ((i >> 8) & ru7.d4);
            bArr2[7] = (byte) (i & ru7.d4);
            dacVar.b(o58Var4, 8, 1);
            return i3 + 9;
        }
        o58 o58Var5 = y9cVar.n;
        int H = o58Var5.H();
        o58Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            o58Var4.K(i4);
            byte[] bArr3 = o58Var4.a;
            o58Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & ru7.d4);
            bArr3[3] = (byte) (i5 & ru7.d4);
        } else {
            o58Var4 = o58Var5;
        }
        dacVar.b(o58Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        y9c y9cVar = this.b;
        y9cVar.d = 0;
        y9cVar.p = 0L;
        y9cVar.q = false;
        y9cVar.k = false;
        y9cVar.o = false;
        y9cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
