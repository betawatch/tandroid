// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c71 extends ka {
    public final u61 c;

    public c71(int i, u61 u61Var) {
        super(i, false);
        this.c = u61Var;
    }

    public final boolean equals(Object obj) {
        u61 u61Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || c71.class != obj.getClass()) {
            return false;
        }
        c71 c71Var = (c71) obj;
        if (this.a != c71Var.a) {
            return false;
        }
        u61 u61Var2 = this.c;
        return u61Var2 == null || (u61Var = c71Var.c) == null || u61Var2.a == u61Var.a;
    }
}
