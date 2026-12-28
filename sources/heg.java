// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class heg implements bi1 {
    public final czf a;

    public heg(czf czfVar) {
        this.a = czfVar;
    }

    @Override // bi1
    public final void a(tgg tggVar) {
        dvh.i(tggVar, "channel must not be null");
    }

    @Override // bi1
    public final void b(tgg tggVar) {
        dvh.i(tggVar, "channel must not be null");
    }

    @Override // bi1
    public final void c(tgg tggVar) {
        dvh.i(tggVar, "channel must not be null");
    }

    @Override // bi1
    public final void d(tgg tggVar) {
        dvh.i(tggVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && heg.class == obj.getClass() && this.a == ((heg) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
