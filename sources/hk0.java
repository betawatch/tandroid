// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hk0 extends y0f {
    public final int c;
    public final int d;

    public hk0(y0f y0fVar, int i, int i2) {
        super(y0fVar);
        this.c = i;
        this.d = i2;
    }

    @Override // y0f
    public final void a(hl0 hl0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                hl0Var.b(31, 5);
                if (i2 > 62) {
                    hl0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    hl0Var.b(Math.min(i2, 31), 5);
                } else {
                    hl0Var.b(i2 - 31, 5);
                }
            }
            hl0Var.b(bArr[this.c + i], 8);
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
