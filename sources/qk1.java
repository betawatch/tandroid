// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qk1 {
    public static final pk1 b = new pk1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof qk1) {
            return this.a.equals(((qk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof ok1) {
            return ((ok1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
