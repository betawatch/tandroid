// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s4e implements sj1 {
    public final npd a;

    public s4e(npd npdVar) {
        this.a = npdVar;
    }

    @Override // sj1
    public final void a(f7e f7eVar) {
        zkf.i(f7eVar, "channel must not be null");
    }

    @Override // sj1
    public final void b(f7e f7eVar) {
        zkf.i(f7eVar, "channel must not be null");
    }

    @Override // sj1
    public final void c(f7e f7eVar) {
        zkf.i(f7eVar, "channel must not be null");
    }

    @Override // sj1
    public final void d(f7e f7eVar) {
        zkf.i(f7eVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && s4e.class == obj.getClass() && this.a == ((s4e) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
