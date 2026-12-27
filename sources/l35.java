// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l35 {
    public final byte a;
    public final int b;
    public final String c;
    public final n25 d;
    public n25[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public l35(int i, int i2, String str, n25 n25Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = n25Var;
        this.e = new n25[Math.max(1, i3)];
    }

    public final void a(n25 n25Var) {
        if (n25Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        n25[] n25VarArr = this.e;
        if (i == n25VarArr.length) {
            n25VarArr = (n25[]) Arrays.copyOf(n25VarArr, i << 1);
            this.e = n25VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        n25VarArr[i2] = n25Var;
    }

    public final k25 b(boolean z) {
        n25[] n25VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            n25[] n25VarArr2 = this.e;
            n25VarArr = i3 == n25VarArr2.length ? n25VarArr2 : (n25[]) Arrays.copyOf(n25VarArr2, i3);
        } else {
            n25[] n25VarArr3 = this.e;
            n25VarArr = n35.e(n25VarArr3, i, n25VarArr3, i, i2);
        }
        return new k25(this.a, this.b, this.c, this.d, n25VarArr);
    }
}
