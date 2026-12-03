// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
