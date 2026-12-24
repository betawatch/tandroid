// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fvd implements xh1 {
    public final wrd a;

    public fvd(wrd wrdVar) {
        this.a = wrdVar;
    }

    @Override // xh1
    public final void a(txd txdVar) {
        raf.i(txdVar, "channel must not be null");
    }

    @Override // xh1
    public final void b(txd txdVar) {
        raf.i(txdVar, "channel must not be null");
    }

    @Override // xh1
    public final void c(txd txdVar) {
        raf.i(txdVar, "channel must not be null");
    }

    @Override // xh1
    public final void d(txd txdVar) {
        raf.i(txdVar, "channel must not be null");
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
