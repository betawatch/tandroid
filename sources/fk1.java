// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fk1 {
    public static final ek1 b = new ek1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof fk1) {
            return this.a.equals(((fk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof dk1) {
            return ((dk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
