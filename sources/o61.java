// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class o61 extends ja {
    public final g61 c;

    public o61(int i, g61 g61Var) {
        super(i, false);
        this.c = g61Var;
    }

    public final boolean equals(Object obj) {
        g61 g61Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || o61.class != obj.getClass()) {
            return false;
        }
        o61 o61Var = (o61) obj;
        if (this.a != o61Var.a) {
            return false;
        }
        g61 g61Var2 = this.c;
        return g61Var2 == null || (g61Var = o61Var.c) == null || g61Var2.a == g61Var.a;
    }
}
