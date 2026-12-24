// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class fnb implements mo4 {
    public final /* synthetic */ xnb a;

    public fnb(xnb xnbVar) {
        this.a = xnbVar;
    }

    @Override // mo4
    public final void setInvert(float f) {
        xnb xnbVar = this.a;
        bm.n3(xnbVar.n, f > 0.5f);
        bm.q3(xnbVar.n, f > 0.5f);
    }

    @Override // mo4
    public final void invalidate() {
    }
}
