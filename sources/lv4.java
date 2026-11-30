// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class lv4 {
    public final byte a;
    public final int b;
    public final String c;
    public final ou4 d;
    public ou4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public lv4(int i, int i2, String str, ou4 ou4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = ou4Var;
        this.e = new ou4[Math.max(1, i3)];
    }

    public final void a(ou4 ou4Var) {
        if (ou4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        ou4[] ou4VarArr = this.e;
        if (i == ou4VarArr.length) {
            ou4VarArr = (ou4[]) Arrays.copyOf(ou4VarArr, i << 1);
            this.e = ou4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        ou4VarArr[i2] = ou4Var;
    }

    public final lu4 b(boolean z) {
        ou4[] ou4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            ou4[] ou4VarArr2 = this.e;
            ou4VarArr = i3 == ou4VarArr2.length ? ou4VarArr2 : (ou4[]) Arrays.copyOf(ou4VarArr2, i3);
        } else {
            ou4[] ou4VarArr3 = this.e;
            ou4VarArr = nv4.d(ou4VarArr3, i, ou4VarArr3, i, i2);
        }
        return new lu4(this.a, this.b, this.c, this.d, ou4VarArr);
    }
}
