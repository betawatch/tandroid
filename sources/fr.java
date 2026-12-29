// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fr extends ot4 {
    public final /* synthetic */ or s;
    public final /* synthetic */ rr w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr(rr rrVar, rr rrVar2, or orVar) {
        super(rrVar2);
        this.w = rrVar;
        this.s = orVar;
    }

    @Override // ot4
    public final vta b() {
        return this.s;
    }

    @Override // ot4
    public final boolean c() {
        rr rrVar = this.w;
        if (rrVar.getInternalPopup().a()) {
            return true;
        }
        rrVar.f.n(ir.b(rrVar), ir.a(rrVar));
        return true;
    }
}
