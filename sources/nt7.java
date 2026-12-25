// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nt7 {
    public final xt7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final nt7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public nt7(tq4 tq4Var, xt7 xt7Var, int i, int i2, int i3, nt7 nt7Var, kyc kycVar) {
        this.a = xt7Var;
        this.b = i;
        xt7 xt7Var2 = xt7.h;
        int i4 = (xt7Var == xt7Var2 || nt7Var == null) ? i2 : nt7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = nt7Var;
        boolean z = false;
        int i5 = nt7Var != null ? nt7Var.f : 0;
        if ((xt7Var == xt7Var2 && nt7Var == null && i4 != 0) || (nt7Var != null && i4 != nt7Var.c)) {
            z = true;
        }
        i5 = (nt7Var == null || xt7Var != nt7Var.a || z) ? i5 + xt7Var.a(kycVar) + 4 : i5;
        int ordinal = xt7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                i5 += i3 != 1 ? 11 : 6;
            } else if (ordinal == 4) {
                i5 += ((String) tq4Var.b).substring(i, i3 + i).getBytes(((rz3) tq4Var.c).a[i2].charset()).length << 3;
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
