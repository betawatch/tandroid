// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nh7 {
    public final xh7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final nh7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public nh7(si4 si4Var, xh7 xh7Var, int i, int i2, int i3, nh7 nh7Var, ogc ogcVar) {
        this.a = xh7Var;
        this.b = i;
        xh7 xh7Var2 = xh7.h;
        int i4 = (xh7Var == xh7Var2 || nh7Var == null) ? i2 : nh7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = nh7Var;
        boolean z = false;
        int i5 = nh7Var != null ? nh7Var.f : 0;
        if ((xh7Var == xh7Var2 && nh7Var == null && i4 != 0) || (nh7Var != null && i4 != nh7Var.c)) {
            z = true;
        }
        i5 = (nh7Var == null || xh7Var != nh7Var.a || z) ? i5 + xh7Var.a(ogcVar) + 4 : i5;
        int ordinal = xh7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) si4Var.b).substring(i, i3 + i).getBytes(((ht3) si4Var.c).a[i2].charset()).length << 3;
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
