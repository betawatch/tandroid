// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pj0 extends ywb {
    public final int c;
    public final int d;

    public pj0(ywb ywbVar, int i, int i2) {
        super(ywbVar);
        this.c = i;
        this.d = i2;
    }

    @Override // ywb
    public final void a(qk0 qk0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                qk0Var.b(31, 5);
                if (i2 > 62) {
                    qk0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    qk0Var.b(Math.min(i2, 31), 5);
                } else {
                    qk0Var.b(i2 - 31, 5);
                }
            }
            qk0Var.b(bArr[this.c + i], 8);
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
