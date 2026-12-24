// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m05 {
    public final vmc a;
    public wmc d;
    public li3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ix4 l;
    public ix4 m;
    public boolean n;
    public final qmc b = new qmc();
    public final ye8 c = new ye8();
    public final ye8 j = new ye8(1);
    public final ye8 k = new ye8();

    public m05(vmc vmcVar, wmc wmcVar, li3 li3Var, ix4 ix4Var) {
        this.a = vmcVar;
        this.d = wmcVar;
        this.e = li3Var;
        this.m = ix4Var;
        if (wsc.f(ix4Var.t)) {
            this.l = ix4Var;
        }
        this.d = wmcVar;
        this.e = li3Var;
        if (this.l == null) {
            vmcVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final pmc b() {
        if (this.n) {
            qmc qmcVar = this.b;
            li3 li3Var = qmcVar.a;
            String str = ayc.a;
            int i = li3Var.a;
            pmc pmcVar = qmcVar.m;
            if (pmcVar == null) {
                pmc[] pmcVarArr = this.d.a.n;
                pmcVar = pmcVarArr == null ? null : pmcVarArr[i];
            }
            if (pmcVar != null && pmcVar.a) {
                return pmcVar;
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
        ye8 ye8Var;
        pmc b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        qmc qmcVar = this.b;
        if (i3 != 0) {
            ye8Var = qmcVar.n;
        } else {
            byte[] bArr = b.e;
            String str = ayc.a;
            int length = bArr.length;
            ye8 ye8Var2 = this.k;
            ye8Var2.L(length, bArr);
            i3 = bArr.length;
            ye8Var = ye8Var2;
        }
        boolean z = qmcVar.k && qmcVar.l[this.f];
        boolean z2 = z || i2 != 0;
        ye8 ye8Var3 = this.j;
        ye8Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        ye8Var3.N(0);
        vmc vmcVar = this.a;
        vmcVar.b(ye8Var3, 1, 1);
        vmcVar.b(ye8Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        ye8 ye8Var4 = this.c;
        if (!z) {
            ye8Var4.K(8);
            byte[] bArr2 = ye8Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & j38.d4);
            bArr2[4] = (byte) ((i >> 24) & j38.d4);
            bArr2[5] = (byte) ((i >> 16) & j38.d4);
            bArr2[6] = (byte) ((i >> 8) & j38.d4);
            bArr2[7] = (byte) (i & j38.d4);
            vmcVar.b(ye8Var4, 8, 1);
            return i3 + 9;
        }
        ye8 ye8Var5 = qmcVar.n;
        int H = ye8Var5.H();
        ye8Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            ye8Var4.K(i4);
            byte[] bArr3 = ye8Var4.a;
            ye8Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & j38.d4);
            bArr3[3] = (byte) (i5 & j38.d4);
        } else {
            ye8Var4 = ye8Var5;
        }
        vmcVar.b(ye8Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        qmc qmcVar = this.b;
        qmcVar.d = 0;
        qmcVar.p = 0L;
        qmcVar.q = false;
        qmcVar.k = false;
        qmcVar.o = false;
        qmcVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
