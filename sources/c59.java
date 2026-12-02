// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class c59 {
    public final Class a;
    public final Class b;

    public c59(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static c59 a(Class cls) {
        return new c59(b59.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c59.class != obj.getClass()) {
            return false;
        }
        c59 c59Var = (c59) obj;
        if (this.b.equals(c59Var.b)) {
            return this.a.equals(c59Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == b59.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
