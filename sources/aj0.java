// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class aj0 extends bzb {
    public final int c;
    public final int d;

    public aj0(bzb bzbVar, int i, int i2) {
        super(bzbVar);
        this.c = i;
        this.d = i2;
    }

    @Override // bzb
    public final void a(bk0 bk0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                bk0Var.b(31, 5);
                if (i2 > 62) {
                    bk0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    bk0Var.b(Math.min(i2, 31), 5);
                } else {
                    bk0Var.b(i2 - 31, 5);
                }
            }
            bk0Var.b(bArr[this.c + i], 8);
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
