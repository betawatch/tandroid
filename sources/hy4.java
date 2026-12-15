// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hy4 {
    public final byte a;
    public final int b;
    public final String c;
    public final ix4 d;
    public ix4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public hy4(int i, int i2, String str, ix4 ix4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = ix4Var;
        this.e = new ix4[Math.max(1, i3)];
    }

    public final void a(ix4 ix4Var) {
        if (ix4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        ix4[] ix4VarArr = this.e;
        if (i == ix4VarArr.length) {
            ix4VarArr = (ix4[]) Arrays.copyOf(ix4VarArr, i << 1);
            this.e = ix4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        ix4VarArr[i2] = ix4Var;
    }

    public final fx4 b(boolean z) {
        ix4[] ix4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            ix4[] ix4VarArr2 = this.e;
            ix4VarArr = i3 == ix4VarArr2.length ? ix4VarArr2 : (ix4[]) Arrays.copyOf(ix4VarArr2, i3);
        } else {
            ix4[] ix4VarArr3 = this.e;
            ix4VarArr = jy4.e(ix4VarArr3, i, ix4VarArr3, i, i2);
        }
        return new fx4(this.a, this.b, this.c, this.d, ix4VarArr);
    }
}
