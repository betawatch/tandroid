// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class n25 {
    public final byte a;
    public final int b;
    public final String c;
    public final q15 d;
    public q15[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public n25(int i, int i2, String str, q15 q15Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = q15Var;
        this.e = new q15[Math.max(1, i3)];
    }

    public final void a(q15 q15Var) {
        if (q15Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        q15[] q15VarArr = this.e;
        if (i == q15VarArr.length) {
            q15VarArr = (q15[]) Arrays.copyOf(q15VarArr, i << 1);
            this.e = q15VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        q15VarArr[i2] = q15Var;
    }

    public final n15 b(boolean z) {
        q15[] q15VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            q15[] q15VarArr2 = this.e;
            q15VarArr = i3 == q15VarArr2.length ? q15VarArr2 : (q15[]) Arrays.copyOf(q15VarArr2, i3);
        } else {
            q15[] q15VarArr3 = this.e;
            q15VarArr = p25.e(q15VarArr3, i, q15VarArr3, i, i2);
        }
        return new n15(this.a, this.b, this.c, this.d, q15VarArr);
    }
}
