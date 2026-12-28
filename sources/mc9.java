// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mc9 extends la {
    public final id9 c;

    public mc9(int i, id9 id9Var) {
        super(i, false);
        this.c = id9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mc9.class == obj.getClass()) {
            mc9 mc9Var = (mc9) obj;
            int i = this.a;
            int i2 = mc9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                id9 id9Var = this.c;
                return id9Var != null && id9Var.equals(mc9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
