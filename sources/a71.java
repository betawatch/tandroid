// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a71 extends ka {
    public final s61 c;

    public a71(int i, s61 s61Var) {
        super(i, false);
        this.c = s61Var;
    }

    public final boolean equals(Object obj) {
        s61 s61Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || a71.class != obj.getClass()) {
            return false;
        }
        a71 a71Var = (a71) obj;
        if (this.a != a71Var.a) {
            return false;
        }
        s61 s61Var2 = this.c;
        return s61Var2 == null || (s61Var = a71Var.c) == null || s61Var2.a == s61Var.a;
    }
}
