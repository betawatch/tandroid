// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j99 {
    public final Class a;
    public final Class b;

    public j99(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static j99 a(Class cls) {
        return new j99(i99.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j99.class != obj.getClass()) {
            return false;
        }
        j99 j99Var = (j99) obj;
        if (this.b.equals(j99Var.b)) {
            return this.a.equals(j99Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == i99.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
