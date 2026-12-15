// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b51 {
    public final Object a;
    public final String b;

    public b51(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + e51.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
