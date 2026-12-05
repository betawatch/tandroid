// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class lx4 {
    public final byte a;
    public final int b;
    public final String c;
    public final nw4 d;
    public nw4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public lx4(int i, int i2, String str, nw4 nw4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = nw4Var;
        this.e = new nw4[Math.max(1, i3)];
    }

    public final void a(nw4 nw4Var) {
        if (nw4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        nw4[] nw4VarArr = this.e;
        if (i == nw4VarArr.length) {
            nw4VarArr = (nw4[]) Arrays.copyOf(nw4VarArr, i << 1);
            this.e = nw4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        nw4VarArr[i2] = nw4Var;
    }

    public final kw4 b(boolean z) {
        nw4[] nw4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            nw4[] nw4VarArr2 = this.e;
            nw4VarArr = i3 == nw4VarArr2.length ? nw4VarArr2 : (nw4[]) Arrays.copyOf(nw4VarArr2, i3);
        } else {
            nw4[] nw4VarArr3 = this.e;
            nw4VarArr = nx4.e(nw4VarArr3, i, nw4VarArr3, i, i2);
        }
        return new kw4(this.a, this.b, this.c, this.d, nw4VarArr);
    }
}
