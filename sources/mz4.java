// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mz4 {
    public final byte a;
    public final int b;
    public final String c;
    public final py4 d;
    public py4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public mz4(int i, int i2, String str, py4 py4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = py4Var;
        this.e = new py4[Math.max(1, i3)];
    }

    public final void a(py4 py4Var) {
        if (py4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        py4[] py4VarArr = this.e;
        if (i == py4VarArr.length) {
            py4VarArr = (py4[]) Arrays.copyOf(py4VarArr, i << 1);
            this.e = py4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        py4VarArr[i2] = py4Var;
    }

    public final my4 b(boolean z) {
        py4[] py4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            py4[] py4VarArr2 = this.e;
            py4VarArr = i3 == py4VarArr2.length ? py4VarArr2 : (py4[]) Arrays.copyOf(py4VarArr2, i3);
        } else {
            py4[] py4VarArr3 = this.e;
            py4VarArr = oz4.e(py4VarArr3, i, py4VarArr3, i, i2);
        }
        return new my4(this.a, this.b, this.c, this.d, py4VarArr);
    }
}
