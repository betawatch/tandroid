// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rj7 {
    public final bk7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final rj7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public rj7(wj4 wj4Var, bk7 bk7Var, int i, int i2, int i3, rj7 rj7Var, bjc bjcVar) {
        this.a = bk7Var;
        this.b = i;
        bk7 bk7Var2 = bk7.h;
        int i4 = (bk7Var == bk7Var2 || rj7Var == null) ? i2 : rj7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = rj7Var;
        boolean z = false;
        int i5 = rj7Var != null ? rj7Var.f : 0;
        if ((bk7Var == bk7Var2 && rj7Var == null && i4 != 0) || (rj7Var != null && i4 != rj7Var.c)) {
            z = true;
        }
        i5 = (rj7Var == null || bk7Var != rj7Var.a || z) ? i5 + bk7Var.a(bjcVar) + 4 : i5;
        int ordinal = bk7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) wj4Var.b).substring(i, i3 + i).getBytes(((gu3) wj4Var.c).a[i2].charset()).length << 3;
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
