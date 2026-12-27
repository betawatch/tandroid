// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ml9 extends na {
    public final jm9 c;

    public ml9(int i, jm9 jm9Var) {
        super(i, false);
        this.c = jm9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ml9.class == obj.getClass()) {
            ml9 ml9Var = (ml9) obj;
            int i = this.a;
            int i2 = ml9Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                jm9 jm9Var = this.c;
                return jm9Var != null && jm9Var.equals(ml9Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
