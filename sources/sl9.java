// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sl9 extends na {
    public final pm9 c;

    public sl9(int i, pm9 pm9Var) {
        super(i, false);
        this.c = pm9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sl9.class == obj.getClass()) {
            sl9 sl9Var = (sl9) obj;
            int i = this.a;
            int i2 = sl9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                pm9 pm9Var = this.c;
                return pm9Var != null && pm9Var.equals(sl9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
