// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bx4 {
    public final byte a;
    public final int b;
    public final String c;
    public final dw4 d;
    public dw4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public bx4(int i, int i2, String str, dw4 dw4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = dw4Var;
        this.e = new dw4[Math.max(1, i3)];
    }

    public final void a(dw4 dw4Var) {
        if (dw4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        dw4[] dw4VarArr = this.e;
        if (i == dw4VarArr.length) {
            dw4VarArr = (dw4[]) Arrays.copyOf(dw4VarArr, i << 1);
            this.e = dw4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        dw4VarArr[i2] = dw4Var;
    }

    public final aw4 b(boolean z) {
        dw4[] dw4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            dw4[] dw4VarArr2 = this.e;
            dw4VarArr = i3 == dw4VarArr2.length ? dw4VarArr2 : (dw4[]) Arrays.copyOf(dw4VarArr2, i3);
        } else {
            dw4[] dw4VarArr3 = this.e;
            dw4VarArr = dx4.e(dw4VarArr3, i, dw4VarArr3, i, i2);
        }
        return new aw4(this.a, this.b, this.c, this.d, dw4VarArr);
    }
}
