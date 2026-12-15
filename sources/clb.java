// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class clb implements no4 {
    public final /* synthetic */ ulb a;

    public clb(ulb ulbVar) {
        this.a = ulbVar;
    }

    @Override // no4
    public final void setInvert(float f) {
        ulb ulbVar = this.a;
        bm.m3(ulbVar.n, f > 0.5f);
        bm.p3(ulbVar.n, f > 0.5f);
    }

    @Override // no4
    public final void invalidate() {
    }
}
