// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class oj0 extends vzb {
    public final int c;
    public final int d;

    public oj0(vzb vzbVar, int i, int i2) {
        super(vzbVar);
        this.c = i;
        this.d = i2;
    }

    @Override // vzb
    public final void a(pk0 pk0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                pk0Var.b(31, 5);
                if (i2 > 62) {
                    pk0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    pk0Var.b(Math.min(i2, 31), 5);
                } else {
                    pk0Var.b(i2 - 31, 5);
                }
            }
            pk0Var.b(bArr[this.c + i], 8);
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
