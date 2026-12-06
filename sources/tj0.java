// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tj0 extends s1c {
    public final int c;
    public final int d;

    public tj0(s1c s1cVar, int i, int i2) {
        super(s1cVar);
        this.c = i;
        this.d = i2;
    }

    @Override // s1c
    public final void a(uk0 uk0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                uk0Var.b(31, 5);
                if (i2 > 62) {
                    uk0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    uk0Var.b(Math.min(i2, 31), 5);
                } else {
                    uk0Var.b(i2 - 31, 5);
                }
            }
            uk0Var.b(bArr[this.c + i], 8);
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
