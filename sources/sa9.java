// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sa9 {
    public final Class a;
    public final Class b;

    public sa9(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static sa9 a(Class cls) {
        return new sa9(ra9.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sa9.class != obj.getClass()) {
            return false;
        }
        sa9 sa9Var = (sa9) obj;
        if (this.b.equals(sa9Var.b)) {
            return this.a.equals(sa9Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == ra9.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
