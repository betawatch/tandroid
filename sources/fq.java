// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
