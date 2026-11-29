// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n69 extends ka {
    public final l79 c;

    public n69(int i, l79 l79Var) {
        super(i, false);
        this.c = l79Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n69.class == obj.getClass()) {
            n69 n69Var = (n69) obj;
            int i = this.a;
            int i2 = n69Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                l79 l79Var = this.c;
                return l79Var != null && l79Var.equals(n69Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
