// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
