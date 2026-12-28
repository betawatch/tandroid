// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class lz4 {
    public final byte a;
    public final int b;
    public final String c;
    public final oy4 d;
    public oy4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public lz4(int i, int i2, String str, oy4 oy4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = oy4Var;
        this.e = new oy4[Math.max(1, i3)];
    }

    public final void a(oy4 oy4Var) {
        if (oy4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        oy4[] oy4VarArr = this.e;
        if (i == oy4VarArr.length) {
            oy4VarArr = (oy4[]) Arrays.copyOf(oy4VarArr, i << 1);
            this.e = oy4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        oy4VarArr[i2] = oy4Var;
    }

    public final ly4 b(boolean z) {
        oy4[] oy4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            oy4[] oy4VarArr2 = this.e;
            oy4VarArr = i3 == oy4VarArr2.length ? oy4VarArr2 : (oy4[]) Arrays.copyOf(oy4VarArr2, i3);
        } else {
            oy4[] oy4VarArr3 = this.e;
            oy4VarArr = nz4.e(oy4VarArr3, i, oy4VarArr3, i, i2);
        }
        return new ly4(this.a, this.b, this.c, this.d, oy4VarArr);
    }
}
