// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nj0 extends vzb {
    public final int c;
    public final int d;

    public nj0(vzb vzbVar, int i, int i2) {
        super(vzbVar);
        this.c = i;
        this.d = i2;
    }

    @Override // vzb
    public final void a(ok0 ok0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                ok0Var.b(31, 5);
                if (i2 > 62) {
                    ok0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    ok0Var.b(Math.min(i2, 31), 5);
                } else {
                    ok0Var.b(i2 - 31, 5);
                }
            }
            ok0Var.b(bArr[this.c + i], 8);
            i++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append(this.c);
        sb.append("::");
        sb.append((r1 + this.d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
