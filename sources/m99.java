// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class m99 {
    public final Class a;
    public final Class b;

    public m99(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static m99 a(Class cls) {
        return new m99(l99.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m99.class != obj.getClass()) {
            return false;
        }
        m99 m99Var = (m99) obj;
        if (this.b.equals(m99Var.b)) {
            return this.a.equals(m99Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == l99.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
