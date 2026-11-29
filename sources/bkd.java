// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bkd implements oh1 {
    public final tgd a;

    public bkd(tgd tgdVar) {
        this.a = tgdVar;
    }

    @Override // oh1
    public final void a(omd omdVar) {
        hze.i(omdVar, "channel must not be null");
    }

    @Override // oh1
    public final void b(omd omdVar) {
        hze.i(omdVar, "channel must not be null");
    }

    @Override // oh1
    public final void c(omd omdVar) {
        hze.i(omdVar, "channel must not be null");
    }

    @Override // oh1
    public final void d(omd omdVar) {
        hze.i(omdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && bkd.class == obj.getClass() && this.a == ((bkd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
