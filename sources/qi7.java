// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qi7 {
    public final aj7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final qi7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public qi7(zi4 zi4Var, aj7 aj7Var, int i, int i2, int i3, qi7 qi7Var, whc whcVar) {
        this.a = aj7Var;
        this.b = i;
        aj7 aj7Var2 = aj7.h;
        int i4 = (aj7Var == aj7Var2 || qi7Var == null) ? i2 : qi7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = qi7Var;
        boolean z = false;
        int i5 = qi7Var != null ? qi7Var.f : 0;
        if ((aj7Var == aj7Var2 && qi7Var == null && i4 != 0) || (qi7Var != null && i4 != qi7Var.c)) {
            z = true;
        }
        i5 = (qi7Var == null || aj7Var != qi7Var.a || z) ? i5 + aj7Var.a(whcVar) + 4 : i5;
        int ordinal = aj7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) zi4Var.b).substring(i, i3 + i).getBytes(((lt3) zi4Var.c).a[i2].charset()).length << 3;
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
