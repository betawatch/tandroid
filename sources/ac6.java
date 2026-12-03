// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ac6 {
    public final Object a;
    public l41 b = new l41();
    public boolean c;
    public boolean d;

    public ac6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ac6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ac6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
