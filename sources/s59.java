// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class s59 {
    public final Class a;
    public final Class b;

    public s59(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static s59 a(Class cls) {
        return new s59(r59.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s59.class != obj.getClass()) {
            return false;
        }
        s59 s59Var = (s59) obj;
        if (this.b.equals(s59Var.b)) {
            return this.a.equals(s59Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == r59.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
