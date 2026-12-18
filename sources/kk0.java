// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kk0 extends rcc {
    public final int c;
    public final int d;

    public kk0(rcc rccVar, int i, int i2) {
        super(rccVar);
        this.c = i;
        this.d = i2;
    }

    @Override // rcc
    public final void a(ll0 ll0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                ll0Var.b(31, 5);
                if (i2 > 62) {
                    ll0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    ll0Var.b(Math.min(i2, 31), 5);
                } else {
                    ll0Var.b(i2 - 31, 5);
                }
            }
            ll0Var.b(bArr[this.c + i], 8);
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
