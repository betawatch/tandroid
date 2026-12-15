// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class my4 {
    public final byte a;
    public final int b;
    public final String c;
    public final nx4 d;
    public nx4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public my4(int i, int i2, String str, nx4 nx4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = nx4Var;
        this.e = new nx4[Math.max(1, i3)];
    }

    public final void a(nx4 nx4Var) {
        if (nx4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        nx4[] nx4VarArr = this.e;
        if (i == nx4VarArr.length) {
            nx4VarArr = (nx4[]) Arrays.copyOf(nx4VarArr, i << 1);
            this.e = nx4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        nx4VarArr[i2] = nx4Var;
    }

    public final kx4 b(boolean z) {
        nx4[] nx4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            nx4[] nx4VarArr2 = this.e;
            nx4VarArr = i3 == nx4VarArr2.length ? nx4VarArr2 : (nx4[]) Arrays.copyOf(nx4VarArr2, i3);
        } else {
            nx4[] nx4VarArr3 = this.e;
            nx4VarArr = oy4.e(nx4VarArr3, i, nx4VarArr3, i, i2);
        }
        return new kx4(this.a, this.b, this.c, this.d, nx4VarArr);
    }
}
