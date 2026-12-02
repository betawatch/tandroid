// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class hw4 {
    public final byte a;
    public final int b;
    public final String c;
    public final kv4 d;
    public kv4[] e;
    public int f;
    public int g = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public hw4(int i, int i2, String str, kv4 kv4Var, int i3) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = kv4Var;
        this.e = new kv4[Math.max(1, i3)];
    }

    public final void a(kv4 kv4Var) {
        if (kv4Var.c && this.g < 0) {
            this.g = this.f;
        }
        int i = this.f;
        kv4[] kv4VarArr = this.e;
        if (i == kv4VarArr.length) {
            kv4VarArr = (kv4[]) Arrays.copyOf(kv4VarArr, i << 1);
            this.e = kv4VarArr;
        }
        int i2 = this.f;
        this.f = i2 + 1;
        kv4VarArr[i2] = kv4Var;
    }

    public final hv4 b(boolean z) {
        kv4[] kv4VarArr;
        int i;
        int i2;
        if (!z || (i = this.g) <= 0 || i >= (i2 = this.f)) {
            int i3 = this.f;
            kv4[] kv4VarArr2 = this.e;
            kv4VarArr = i3 == kv4VarArr2.length ? kv4VarArr2 : (kv4[]) Arrays.copyOf(kv4VarArr2, i3);
        } else {
            kv4[] kv4VarArr3 = this.e;
            kv4VarArr = jw4.e(kv4VarArr3, i, kv4VarArr3, i, i2);
        }
        return new hv4(this.a, this.b, this.c, this.d, kv4VarArr);
    }
}
