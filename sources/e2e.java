// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e2e implements ui1 {
    public final ymd a;

    public e2e(ymd ymdVar) {
        this.a = ymdVar;
    }

    @Override // ui1
    public final void a(q4e q4eVar) {
        mif.i(q4eVar, "channel must not be null");
    }

    @Override // ui1
    public final void b(q4e q4eVar) {
        mif.i(q4eVar, "channel must not be null");
    }

    @Override // ui1
    public final void c(q4e q4eVar) {
        mif.i(q4eVar, "channel must not be null");
    }

    @Override // ui1
    public final void d(q4e q4eVar) {
        mif.i(q4eVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && e2e.class == obj.getClass() && this.a == ((e2e) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
