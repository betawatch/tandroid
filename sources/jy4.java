// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jy4 {
    public final byte a;
    public final int b;
    public final String c;
    public final kx4 d;
    public kx4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public jy4(int i, int i2, String str, kx4 kx4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = kx4Var;
        this.e = new kx4[Math.max(1, i3)];
    }

    public final void a(kx4 kx4Var) {
        if (kx4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        kx4[] kx4VarArr = this.e;
        if (i == kx4VarArr.length) {
            kx4VarArr = (kx4[]) Arrays.copyOf(kx4VarArr, i << 1);
            this.e = kx4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        kx4VarArr[i2] = kx4Var;
    }

    public final hx4 b(boolean z) {
        kx4[] kx4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            kx4[] kx4VarArr2 = this.e;
            kx4VarArr = i3 == kx4VarArr2.length ? kx4VarArr2 : (kx4[]) Arrays.copyOf(kx4VarArr2, i3);
        } else {
            kx4[] kx4VarArr3 = this.e;
            kx4VarArr = ly4.e(kx4VarArr3, i, kx4VarArr3, i, i2);
        }
        return new hx4(this.a, this.b, this.c, this.d, kx4VarArr);
    }
}
