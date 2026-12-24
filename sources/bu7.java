// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bu7 {
    public final lu7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final bu7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public bu7(vq4 vq4Var, lu7 lu7Var, int i, int i2, int i3, bu7 bu7Var, vzc vzcVar) {
        this.a = lu7Var;
        this.b = i;
        lu7 lu7Var2 = lu7.h;
        int i4 = (lu7Var == lu7Var2 || bu7Var == null) ? i2 : bu7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = bu7Var;
        boolean z = false;
        int i5 = bu7Var != null ? bu7Var.f : 0;
        if ((lu7Var == lu7Var2 && bu7Var == null && i4 != 0) || (bu7Var != null && i4 != bu7Var.c)) {
            z = true;
        }
        i5 = (bu7Var == null || lu7Var != bu7Var.a || z) ? i5 + lu7Var.a(vzcVar) + 4 : i5;
        int ordinal = lu7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) vq4Var.b).substring(i, i3 + i).getBytes(((tz3) vq4Var.c).a[i2].charset()).length << 3;
                if (z) {
                    i5 += 12;
                }
            } else if (ordinal == 6) {
                i5 += 13;
            }
        } else {
            i5 += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
        }
        this.f = i5;
    }
}
