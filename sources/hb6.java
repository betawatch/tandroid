// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hb6 {
    public final Object a;
    public z31 b = new z31();
    public boolean c;
    public boolean d;

    public hb6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hb6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((hb6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
