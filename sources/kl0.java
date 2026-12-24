// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kl0 extends xec {
    public final int c;
    public final int d;

    public kl0(xec xecVar, int i, int i2) {
        super(xecVar);
        this.c = i;
        this.d = i2;
    }

    @Override // xec
    public final void a(lm0 lm0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                lm0Var.b(31, 5);
                if (i2 > 62) {
                    lm0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    lm0Var.b(Math.min(i2, 31), 5);
                } else {
                    lm0Var.b(i2 - 31, 5);
                }
            }
            lm0Var.b(bArr[this.c + i], 8);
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
