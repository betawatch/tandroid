// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class te6 {
    public final Object a;
    public w41 b = new w41();
    public boolean c;
    public boolean d;

    public te6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || te6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((te6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
