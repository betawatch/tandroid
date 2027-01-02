// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gz5 implements Comparable {
    public static final gz5 b = new gz5();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        gz5 gz5Var = (gz5) obj;
        gz5Var.getClass();
        return this.a - gz5Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        gz5 gz5Var = obj instanceof gz5 ? (gz5) obj : null;
        return gz5Var != null && this.a == gz5Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
