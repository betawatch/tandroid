// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class g96 {
    public final Object a;
    public o31 b = new o31();
    public boolean c;
    public boolean d;

    public g96(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g96.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((g96) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
