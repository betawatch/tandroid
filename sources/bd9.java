// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bd9 extends na {
    public final yd9 c;

    public bd9(int i, yd9 yd9Var) {
        super(i, false);
        this.c = yd9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bd9.class == obj.getClass()) {
            bd9 bd9Var = (bd9) obj;
            int i = this.a;
            int i2 = bd9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                yd9 yd9Var = this.c;
                return yd9Var != null && yd9Var.equals(bd9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
