// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lnd implements ph1 {
    public final ckd a;

    public lnd(ckd ckdVar) {
        this.a = ckdVar;
    }

    @Override // ph1
    public final void a(zpd zpdVar) {
        v2f.i(zpdVar, "channel must not be null");
    }

    @Override // ph1
    public final void b(zpd zpdVar) {
        v2f.i(zpdVar, "channel must not be null");
    }

    @Override // ph1
    public final void c(zpd zpdVar) {
        v2f.i(zpdVar, "channel must not be null");
    }

    @Override // ph1
    public final void d(zpd zpdVar) {
        v2f.i(zpdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && lnd.class == obj.getClass() && this.a == ((lnd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
