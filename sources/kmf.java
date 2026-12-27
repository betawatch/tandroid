// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kmf implements lj1 {
    public final d7f a;

    public kmf(d7f d7fVar) {
        this.a = d7fVar;
    }

    @Override // lj1
    public final void a(xof xofVar) {
        t2h.i(xofVar, "channel must not be null");
    }

    @Override // lj1
    public final void b(xof xofVar) {
        t2h.i(xofVar, "channel must not be null");
    }

    @Override // lj1
    public final void c(xof xofVar) {
        t2h.i(xofVar, "channel must not be null");
    }

    @Override // lj1
    public final void d(xof xofVar) {
        t2h.i(xofVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && kmf.class == obj.getClass() && this.a == ((kmf) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
