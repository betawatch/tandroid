// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rt4 {
    public final m8f a;
    public n8f d;
    public rd3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public qq4 l;
    public qq4 m;
    public boolean n;
    public final h8f b = new h8f();
    public final h48 c = new h48();
    public final h48 j = new h48(1);
    public final h48 k = new h48();

    public rt4(m8f m8fVar, n8f n8fVar, rd3 rd3Var, qq4 qq4Var) {
        this.a = m8fVar;
        this.d = n8fVar;
        this.e = rd3Var;
        this.m = qq4Var;
        if (vcg.e(qq4Var.t)) {
            this.l = qq4Var;
        }
        this.d = n8fVar;
        this.e = rd3Var;
        if (this.l == null) {
            m8fVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final g8f b() {
        if (this.n) {
            h8f h8fVar = this.b;
            rd3 rd3Var = h8fVar.a;
            String str = pjf.a;
            int i = rd3Var.a;
            g8f g8fVar = h8fVar.m;
            if (g8fVar == null) {
                g8f[] g8fVarArr = this.d.a.n;
                g8fVar = g8fVarArr == null ? null : g8fVarArr[i];
            }
            if (g8fVar != null && g8fVar.a) {
                return g8fVar;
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
        h48 h48Var;
        g8f b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        h8f h8fVar = this.b;
        if (i3 != 0) {
            h48Var = h8fVar.n;
        } else {
            byte[] bArr = b.e;
            String str = pjf.a;
            int length = bArr.length;
            h48 h48Var2 = this.k;
            h48Var2.L(length, bArr);
            i3 = bArr.length;
            h48Var = h48Var2;
        }
        boolean z = h8fVar.k && h8fVar.l[this.f];
        boolean z2 = z || i2 != 0;
        h48 h48Var3 = this.j;
        h48Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        h48Var3.N(0);
        m8f m8fVar = this.a;
        m8fVar.b(h48Var3, 1, 1);
        m8fVar.b(h48Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        h48 h48Var4 = this.c;
        if (!z) {
            h48Var4.K(8);
            byte[] bArr2 = h48Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & ws7.d4);
            bArr2[4] = (byte) ((i >> 24) & ws7.d4);
            bArr2[5] = (byte) ((i >> 16) & ws7.d4);
            bArr2[6] = (byte) ((i >> 8) & ws7.d4);
            bArr2[7] = (byte) (i & ws7.d4);
            m8fVar.b(h48Var4, 8, 1);
            return i3 + 9;
        }
        h48 h48Var5 = h8fVar.n;
        int H = h48Var5.H();
        h48Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            h48Var4.K(i4);
            byte[] bArr3 = h48Var4.a;
            h48Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & ws7.d4);
            bArr3[3] = (byte) (i5 & ws7.d4);
        } else {
            h48Var4 = h48Var5;
        }
        m8fVar.b(h48Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        h8f h8fVar = this.b;
        h8fVar.d = 0;
        h8fVar.p = 0L;
        h8fVar.q = false;
        h8fVar.k = false;
        h8fVar.o = false;
        h8fVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
