// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d71 extends na {
    public final w61 c;

    public d71(int i, w61 w61Var) {
        super(i, false);
        this.c = w61Var;
    }

    public final boolean equals(Object obj) {
        w61 w61Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || d71.class != obj.getClass()) {
            return false;
        }
        d71 d71Var = (d71) obj;
        if (this.a != d71Var.a) {
            return false;
        }
        w61 w61Var2 = this.c;
        return w61Var2 == null || (w61Var = d71Var.c) == null || w61Var2.a == w61Var.a;
    }
}
