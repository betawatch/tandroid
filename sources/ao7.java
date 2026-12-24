// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ao7 {
    public final ko7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final ao7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public ao7(sl4 sl4Var, ko7 ko7Var, int i, int i2, int i3, ao7 ao7Var, nrc nrcVar) {
        this.a = ko7Var;
        this.b = i;
        ko7 ko7Var2 = ko7.h;
        int i4 = (ko7Var == ko7Var2 || ao7Var == null) ? i2 : ao7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = ao7Var;
        boolean z = false;
        int i5 = ao7Var != null ? ao7Var.f : 0;
        if ((ko7Var == ko7Var2 && ao7Var == null && i4 != 0) || (ao7Var != null && i4 != ao7Var.c)) {
            z = true;
        }
        i5 = (ao7Var == null || ko7Var != ao7Var.a || z) ? i5 + ko7Var.a(nrcVar) + 4 : i5;
        int ordinal = ko7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) sl4Var.b).substring(i, i3 + i).getBytes(((zv3) sl4Var.c).a[i2].charset()).length << 3;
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
