// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
