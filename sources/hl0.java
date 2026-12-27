// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hl0 extends owd {
    public final int c;
    public final int d;

    public hl0(owd owdVar, int i, int i2) {
        super(owdVar);
        this.c = i;
        this.d = i2;
    }

    @Override // owd
    public final void a(im0 im0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                im0Var.b(31, 5);
                if (i2 > 62) {
                    im0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    im0Var.b(Math.min(i2, 31), 5);
                } else {
                    im0Var.b(i2 - 31, 5);
                }
            }
            im0Var.b(bArr[this.c + i], 8);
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
