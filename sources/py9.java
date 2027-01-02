// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class py9 {
    public final sy9 a;
    public final sy9 b;

    public py9(sy9 sy9Var, sy9 sy9Var2) {
        this.a = sy9Var;
        this.b = sy9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || py9.class != obj.getClass()) {
            return false;
        }
        py9 py9Var = (py9) obj;
        return this.a.equals(py9Var.a) && this.b.equals(py9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        sy9 sy9Var = this.a;
        sb.append(sy9Var);
        sy9 sy9Var2 = this.b;
        if (sy9Var.equals(sy9Var2)) {
            str = "";
        } else {
            str = ", " + sy9Var2;
        }
        return b50.k(sb, str, "]");
    }
}
