// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hw4 {
    public final e0f a;
    public f0f d;
    public jf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public et4 l;
    public et4 m;
    public boolean n;
    public final zze b = new zze();
    public final r88 c = new r88();
    public final r88 j = new r88(1);
    public final r88 k = new r88();

    public hw4(e0f e0fVar, f0f f0fVar, jf3 jf3Var, et4 et4Var) {
        this.a = e0fVar;
        this.d = f0fVar;
        this.e = jf3Var;
        this.m = et4Var;
        if (f5g.e(et4Var.t)) {
            this.l = et4Var;
        }
        this.d = f0fVar;
        this.e = jf3Var;
        if (this.l == null) {
            e0fVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final yze b() {
        if (this.n) {
            zze zzeVar = this.b;
            jf3 jf3Var = zzeVar.a;
            String str = lbf.a;
            int i = jf3Var.a;
            yze yzeVar = zzeVar.m;
            if (yzeVar == null) {
                yze[] yzeVarArr = this.d.a.n;
                yzeVar = yzeVarArr == null ? null : yzeVarArr[i];
            }
            if (yzeVar != null && yzeVar.a) {
                return yzeVar;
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
        r88 r88Var;
        yze b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        zze zzeVar = this.b;
        if (i3 != 0) {
            r88Var = zzeVar.n;
        } else {
            byte[] bArr = b.e;
            String str = lbf.a;
            int length = bArr.length;
            r88 r88Var2 = this.k;
            r88Var2.L(length, bArr);
            i3 = bArr.length;
            r88Var = r88Var2;
        }
        boolean z = zzeVar.k && zzeVar.l[this.f];
        boolean z2 = z || i2 != 0;
        r88 r88Var3 = this.j;
        r88Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        r88Var3.N(0);
        e0f e0fVar = this.a;
        e0fVar.b(r88Var3, 1, 1);
        e0fVar.b(r88Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        r88 r88Var4 = this.c;
        if (!z) {
            r88Var4.K(8);
            byte[] bArr2 = r88Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & ex7.d4);
            bArr2[4] = (byte) ((i >> 24) & ex7.d4);
            bArr2[5] = (byte) ((i >> 16) & ex7.d4);
            bArr2[6] = (byte) ((i >> 8) & ex7.d4);
            bArr2[7] = (byte) (i & ex7.d4);
            e0fVar.b(r88Var4, 8, 1);
            return i3 + 9;
        }
        r88 r88Var5 = zzeVar.n;
        int H = r88Var5.H();
        r88Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            r88Var4.K(i4);
            byte[] bArr3 = r88Var4.a;
            r88Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & ex7.d4);
            bArr3[3] = (byte) (i5 & ex7.d4);
        } else {
            r88Var4 = r88Var5;
        }
        e0fVar.b(r88Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        zze zzeVar = this.b;
        zzeVar.d = 0;
        zzeVar.p = 0L;
        zzeVar.q = false;
        zzeVar.k = false;
        zzeVar.o = false;
        zzeVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
