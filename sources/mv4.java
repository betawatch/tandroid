// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mv4 {
    public final wec a;
    public xec d;
    public hf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public is4 l;
    public is4 m;
    public boolean n;
    public final rec b = new rec();
    public final m88 c = new m88();
    public final m88 j = new m88(1);
    public final m88 k = new m88();

    public mv4(wec wecVar, xec xecVar, hf3 hf3Var, is4 is4Var) {
        this.a = wecVar;
        this.d = xecVar;
        this.e = hf3Var;
        this.m = is4Var;
        if (nkc.f(is4Var.t)) {
            this.l = is4Var;
        }
        this.d = xecVar;
        this.e = hf3Var;
        if (this.l == null) {
            wecVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final qec b() {
        if (this.n) {
            rec recVar = this.b;
            hf3 hf3Var = recVar.a;
            String str = spc.a;
            int i = hf3Var.a;
            qec qecVar = recVar.m;
            if (qecVar == null) {
                qec[] qecVarArr = this.d.a.n;
                qecVar = qecVarArr == null ? null : qecVarArr[i];
            }
            if (qecVar != null && qecVar.a) {
                return qecVar;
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
        m88 m88Var;
        qec b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        rec recVar = this.b;
        if (i3 != 0) {
            m88Var = recVar.n;
        } else {
            byte[] bArr = b.e;
            String str = spc.a;
            int length = bArr.length;
            m88 m88Var2 = this.k;
            m88Var2.L(length, bArr);
            i3 = bArr.length;
            m88Var = m88Var2;
        }
        boolean z = recVar.k && recVar.l[this.f];
        boolean z2 = z || i2 != 0;
        m88 m88Var3 = this.j;
        m88Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        m88Var3.N(0);
        wec wecVar = this.a;
        wecVar.b(m88Var3, 1, 1);
        wecVar.b(m88Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        m88 m88Var4 = this.c;
        if (!z) {
            m88Var4.K(8);
            byte[] bArr2 = m88Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & xw7.d4);
            bArr2[4] = (byte) ((i >> 24) & xw7.d4);
            bArr2[5] = (byte) ((i >> 16) & xw7.d4);
            bArr2[6] = (byte) ((i >> 8) & xw7.d4);
            bArr2[7] = (byte) (i & xw7.d4);
            wecVar.b(m88Var4, 8, 1);
            return i3 + 9;
        }
        m88 m88Var5 = recVar.n;
        int H = m88Var5.H();
        m88Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            m88Var4.K(i4);
            byte[] bArr3 = m88Var4.a;
            m88Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & xw7.d4);
            bArr3[3] = (byte) (i5 & xw7.d4);
        } else {
            m88Var4 = m88Var5;
        }
        wecVar.b(m88Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        rec recVar = this.b;
        recVar.d = 0;
        recVar.p = 0L;
        recVar.q = false;
        recVar.k = false;
        recVar.o = false;
        recVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
