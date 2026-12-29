// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fl1 {
    public static final el1 b = new el1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof fl1) {
            return this.a.equals(((fl1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof dl1) {
            return ((dl1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
