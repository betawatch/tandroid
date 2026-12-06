// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class l79 {
    public final Class a;
    public final Class b;

    public l79(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static l79 a(Class cls) {
        return new l79(k79.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l79.class != obj.getClass()) {
            return false;
        }
        l79 l79Var = (l79) obj;
        if (this.b.equals(l79Var.b)) {
            return this.a.equals(l79Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == k79.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
