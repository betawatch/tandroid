// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ur extends qx4 {
    public final /* synthetic */ ds s;
    public final /* synthetic */ gs w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur(gs gsVar, gs gsVar2, ds dsVar) {
        super(gsVar2);
        this.w = gsVar;
        this.s = dsVar;
    }

    @Override // qx4
    public final i2b b() {
        return this.s;
    }

    @Override // qx4
    public final boolean c() {
        gs gsVar = this.w;
        if (gsVar.getInternalPopup().a()) {
            return true;
        }
        gsVar.f.m(xr.b(gsVar), xr.a(gsVar));
        return true;
    }
}
