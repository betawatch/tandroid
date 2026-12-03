// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class bc6 {
    public final Object a;
    public l41 b = new l41();
    public boolean c;
    public boolean d;

    public bc6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bc6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((bc6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
