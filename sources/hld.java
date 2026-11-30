// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hld implements qg1 {
    public final zhd a;

    public hld(zhd zhdVar) {
        this.a = zhdVar;
    }

    @Override // qg1
    public final void a(und undVar) {
        r0f.i(undVar, "channel must not be null");
    }

    @Override // qg1
    public final void b(und undVar) {
        r0f.i(undVar, "channel must not be null");
    }

    @Override // qg1
    public final void c(und undVar) {
        r0f.i(undVar, "channel must not be null");
    }

    @Override // qg1
    public final void d(und undVar) {
        r0f.i(undVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && hld.class == obj.getClass() && this.a == ((hld) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
