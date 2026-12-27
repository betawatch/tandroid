// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dl6 {
    public final Object a;
    public h61 b = new h61();
    public boolean c;
    public boolean d;

    public dl6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dl6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((dl6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
