// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class big implements ci1 {
    public final w2g a;

    public big(w2g w2gVar) {
        this.a = w2gVar;
    }

    @Override // ci1
    public final void a(nkg nkgVar) {
        ryh.i(nkgVar, "channel must not be null");
    }

    @Override // ci1
    public final void b(nkg nkgVar) {
        ryh.i(nkgVar, "channel must not be null");
    }

    @Override // ci1
    public final void c(nkg nkgVar) {
        ryh.i(nkgVar, "channel must not be null");
    }

    @Override // ci1
    public final void d(nkg nkgVar) {
        ryh.i(nkgVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && big.class == obj.getClass() && this.a == ((big) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
