// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fq extends nr4 {
    public final /* synthetic */ oq s;
    public final /* synthetic */ rq w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq(rq rqVar, rq rqVar2, oq oqVar) {
        super(rqVar2);
        this.w = rqVar;
        this.s = oqVar;
    }

    @Override // nr4
    public final fqa b() {
        return this.s;
    }

    @Override // nr4
    public final boolean c() {
        rq rqVar = this.w;
        if (rqVar.getInternalPopup().a()) {
            return true;
        }
        rqVar.f.m(iq.b(rqVar), iq.a(rqVar));
        return true;
    }
}
