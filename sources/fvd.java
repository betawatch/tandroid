// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fvd implements xh1 {
    public final wrd a;

    public fvd(wrd wrdVar) {
        this.a = wrdVar;
    }

    @Override // xh1
    public final void a(txd txdVar) {
        saf.i(txdVar, "channel must not be null");
    }

    @Override // xh1
    public final void b(txd txdVar) {
        saf.i(txdVar, "channel must not be null");
    }

    @Override // xh1
    public final void c(txd txdVar) {
        saf.i(txdVar, "channel must not be null");
    }

    @Override // xh1
    public final void d(txd txdVar) {
        saf.i(txdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && fvd.class == obj.getClass() && this.a == ((fvd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
