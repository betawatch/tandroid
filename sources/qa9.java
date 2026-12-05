// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qa9 extends ka {
    public final nb9 c;

    public qa9(int i, nb9 nb9Var) {
        super(i, false);
        this.c = nb9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qa9.class == obj.getClass()) {
            qa9 qa9Var = (qa9) obj;
            int i = this.a;
            int i2 = qa9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                nb9 nb9Var = this.c;
                return nb9Var != null && nb9Var.equals(qa9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
