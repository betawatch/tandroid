// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sk9 extends na {
    public final pl9 c;

    public sk9(int i, pl9 pl9Var) {
        super(i, false);
        this.c = pl9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sk9.class == obj.getClass()) {
            sk9 sk9Var = (sk9) obj;
            int i = this.a;
            int i2 = sk9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                pl9 pl9Var = this.c;
                return pl9Var != null && pl9Var.equals(sk9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
