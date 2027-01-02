// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f59 extends na {
    public final a69 c;

    public f59(int i, a69 a69Var) {
        super(i, false);
        this.c = a69Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f59.class == obj.getClass()) {
            f59 f59Var = (f59) obj;
            int i = this.a;
            int i2 = f59Var.a;
            if (i == i2 && (i == 0 || i == 3)) {
                a69 a69Var = this.c;
                return a69Var != null && a69Var.equals(f59Var.c);
            }
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
