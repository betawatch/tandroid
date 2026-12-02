// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class aj0 extends dzb {
    public final int c;
    public final int d;

    public aj0(dzb dzbVar, int i, int i2) {
        super(dzbVar);
        this.c = i;
        this.d = i2;
    }

    @Override // dzb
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
