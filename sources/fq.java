// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fq extends mr4 {
    public final /* synthetic */ oq s;
    public final /* synthetic */ rq w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq(rq rqVar, rq rqVar2, oq oqVar) {
        super(rqVar2);
        this.w = rqVar;
        this.s = oqVar;
    }

    @Override // mr4
    public final eqa b() {
        return this.s;
    }

    @Override // mr4
    public final boolean c() {
        rq rqVar = this.w;
        if (rqVar.getInternalPopup().a()) {
            return true;
        }
        rqVar.f.m(iq.b(rqVar), iq.a(rqVar));
        return true;
    }
}
