// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fr extends nt4 {
    public final /* synthetic */ or s;
    public final /* synthetic */ rr w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr(rr rrVar, rr rrVar2, or orVar) {
        super(rrVar2);
        this.w = rrVar;
        this.s = orVar;
    }

    @Override // nt4
    public final csa b() {
        return this.s;
    }

    @Override // nt4
    public final boolean c() {
        rr rrVar = this.w;
        if (rrVar.getInternalPopup().a()) {
            return true;
        }
        rrVar.f.n(ir.b(rrVar), ir.a(rrVar));
        return true;
    }
}
