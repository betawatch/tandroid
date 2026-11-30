// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g69 extends ja {
    public final e79 c;

    public g69(int i, e79 e79Var) {
        super(i, false);
        this.c = e79Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g69.class == obj.getClass()) {
            g69 g69Var = (g69) obj;
            int i = this.a;
            int i2 = g69Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                e79 e79Var = this.c;
                return e79Var != null && e79Var.equals(g69Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
