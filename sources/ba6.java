// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ba6 {
    public final Object a;
    public n41 b = new n41();
    public boolean c;
    public boolean d;

    public ba6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ba6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ba6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
