// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class eh9 {
    public final Class a;
    public final Class b;

    public eh9(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static eh9 a(Class cls) {
        return new eh9(dh9.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eh9.class != obj.getClass()) {
            return false;
        }
        eh9 eh9Var = (eh9) obj;
        if (this.b.equals(eh9Var.b)) {
            return this.a.equals(eh9Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == dh9.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
