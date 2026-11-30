// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ja6 {
    public final Object a;
    public o31 b = new o31();
    public boolean c;
    public boolean d;

    public ja6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ja6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ja6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
