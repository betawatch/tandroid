// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rx4 {
    public final byte a;
    public final int b;
    public final String c;
    public final sw4 d;
    public sw4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public rx4(int i, int i2, String str, sw4 sw4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = sw4Var;
        this.e = new sw4[Math.max(1, i3)];
    }

    public final void a(sw4 sw4Var) {
        if (sw4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        sw4[] sw4VarArr = this.e;
        if (i == sw4VarArr.length) {
            sw4VarArr = (sw4[]) Arrays.copyOf(sw4VarArr, i << 1);
            this.e = sw4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        sw4VarArr[i2] = sw4Var;
    }

    public final pw4 b(boolean z) {
        sw4[] sw4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            sw4[] sw4VarArr2 = this.e;
            sw4VarArr = i3 == sw4VarArr2.length ? sw4VarArr2 : (sw4[]) Arrays.copyOf(sw4VarArr2, i3);
        } else {
            sw4[] sw4VarArr3 = this.e;
            sw4VarArr = tx4.e(sw4VarArr3, i, sw4VarArr3, i, i2);
        }
        return new pw4(this.a, this.b, this.c, this.d, sw4VarArr);
    }
}
