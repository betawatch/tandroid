// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class iw4 {
    public final byte a;
    public final int b;
    public final String c;
    public final lv4 d;
    public lv4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public iw4(int i, int i2, String str, lv4 lv4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = lv4Var;
        this.e = new lv4[Math.max(1, i3)];
    }

    public final void a(lv4 lv4Var) {
        if (lv4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        lv4[] lv4VarArr = this.e;
        if (i == lv4VarArr.length) {
            lv4VarArr = (lv4[]) Arrays.copyOf(lv4VarArr, i << 1);
            this.e = lv4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        lv4VarArr[i2] = lv4Var;
    }

    public final iv4 b(boolean z) {
        lv4[] lv4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            lv4[] lv4VarArr2 = this.e;
            lv4VarArr = i3 == lv4VarArr2.length ? lv4VarArr2 : (lv4[]) Arrays.copyOf(lv4VarArr2, i3);
        } else {
            lv4[] lv4VarArr3 = this.e;
            lv4VarArr = kw4.e(lv4VarArr3, i, lv4VarArr3, i, i2);
        }
        return new iv4(this.a, this.b, this.c, this.d, lv4VarArr);
    }
}
