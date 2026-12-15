// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cv4 {
    public final wbc a;
    public xbc d;
    public lf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public fs4 l;
    public fs4 m;
    public boolean n;
    public final rbc b = new rbc();
    public final p68 c = new p68();
    public final p68 j = new p68(1);
    public final p68 k = new p68();

    public cv4(wbc wbcVar, xbc xbcVar, lf3 lf3Var, fs4 fs4Var) {
        this.a = wbcVar;
        this.d = xbcVar;
        this.e = lf3Var;
        this.m = fs4Var;
        if (ied.e(fs4Var.t)) {
            this.l = fs4Var;
        }
        this.d = xbcVar;
        this.e = lf3Var;
        if (this.l == null) {
            wbcVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final qbc b() {
        if (this.n) {
            rbc rbcVar = this.b;
            lf3 lf3Var = rbcVar.a;
            String str = gmc.a;
            int i = lf3Var.a;
            qbc qbcVar = rbcVar.m;
            if (qbcVar == null) {
                qbc[] qbcVarArr = this.d.a.n;
                qbcVar = qbcVarArr == null ? null : qbcVarArr[i];
            }
            if (qbcVar != null && qbcVar.a) {
                return qbcVar;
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
        p68 p68Var;
        qbc b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        rbc rbcVar = this.b;
        if (i3 != 0) {
            p68Var = rbcVar.n;
        } else {
            byte[] bArr = b.e;
            String str = gmc.a;
            int length = bArr.length;
            p68 p68Var2 = this.k;
            p68Var2.L(length, bArr);
            i3 = bArr.length;
            p68Var = p68Var2;
        }
        boolean z = rbcVar.k && rbcVar.l[this.f];
        boolean z2 = z || i2 != 0;
        p68 p68Var3 = this.j;
        p68Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        p68Var3.N(0);
        wbc wbcVar = this.a;
        wbcVar.b(p68Var3, 1, 1);
        wbcVar.b(p68Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        p68 p68Var4 = this.c;
        if (!z) {
            p68Var4.K(8);
            byte[] bArr2 = p68Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & ov7.d4);
            bArr2[4] = (byte) ((i >> 24) & ov7.d4);
            bArr2[5] = (byte) ((i >> 16) & ov7.d4);
            bArr2[6] = (byte) ((i >> 8) & ov7.d4);
            bArr2[7] = (byte) (i & ov7.d4);
            wbcVar.b(p68Var4, 8, 1);
            return i3 + 9;
        }
        p68 p68Var5 = rbcVar.n;
        int H = p68Var5.H();
        p68Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            p68Var4.K(i4);
            byte[] bArr3 = p68Var4.a;
            p68Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & ov7.d4);
            bArr3[3] = (byte) (i5 & ov7.d4);
        } else {
            p68Var4 = p68Var5;
        }
        wbcVar.b(p68Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        rbc rbcVar = this.b;
        rbcVar.d = 0;
        rbcVar.p = 0L;
        rbcVar.q = false;
        rbcVar.k = false;
        rbcVar.o = false;
        rbcVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
