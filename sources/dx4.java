// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class dx4 {
    public final byte a;
    public final int b;
    public final String c;
    public final fw4 d;
    public fw4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public dx4(int i, int i2, String str, fw4 fw4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = fw4Var;
        this.e = new fw4[Math.max(1, i3)];
    }

    public final void a(fw4 fw4Var) {
        if (fw4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        fw4[] fw4VarArr = this.e;
        if (i == fw4VarArr.length) {
            fw4VarArr = (fw4[]) Arrays.copyOf(fw4VarArr, i << 1);
            this.e = fw4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        fw4VarArr[i2] = fw4Var;
    }

    public final cw4 b(boolean z) {
        fw4[] fw4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            fw4[] fw4VarArr2 = this.e;
            fw4VarArr = i3 == fw4VarArr2.length ? fw4VarArr2 : (fw4[]) Arrays.copyOf(fw4VarArr2, i3);
        } else {
            fw4[] fw4VarArr3 = this.e;
            fw4VarArr = fx4.e(fw4VarArr3, i, fw4VarArr3, i, i2);
        }
        return new cw4(this.a, this.b, this.c, this.d, fw4VarArr);
    }
}
