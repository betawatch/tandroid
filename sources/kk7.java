// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kk7 {
    public final uk7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final kk7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public kk7(pk4 pk4Var, uk7 uk7Var, int i, int i2, int i3, kk7 kk7Var, xjc xjcVar) {
        this.a = uk7Var;
        this.b = i;
        uk7 uk7Var2 = uk7.h;
        int i4 = (uk7Var == uk7Var2 || kk7Var == null) ? i2 : kk7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = kk7Var;
        boolean z = false;
        int i5 = kk7Var != null ? kk7Var.f : 0;
        if ((uk7Var == uk7Var2 && kk7Var == null && i4 != 0) || (kk7Var != null && i4 != kk7Var.c)) {
            z = true;
        }
        i5 = (kk7Var == null || uk7Var != kk7Var.a || z) ? i5 + uk7Var.a(xjcVar) + 4 : i5;
        int ordinal = uk7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) pk4Var.b).substring(i, i3 + i).getBytes(((zu3) pk4Var.c).a[i2].charset()).length << 3;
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
