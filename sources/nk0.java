// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nk0 extends bpe {
    public final int c;
    public final int d;

    public nk0(bpe bpeVar, int i, int i2) {
        super(bpeVar);
        this.c = i;
        this.d = i2;
    }

    @Override // bpe
    public final void a(nl0 nl0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                nl0Var.b(31, 5);
                if (i2 > 62) {
                    nl0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    nl0Var.b(Math.min(i2, 31), 5);
                } else {
                    nl0Var.b(i2 - 31, 5);
                }
            }
            nl0Var.b(bArr[this.c + i], 8);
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
