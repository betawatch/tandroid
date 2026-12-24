// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ur extends sx4 {
    public final /* synthetic */ ds s;
    public final /* synthetic */ gs w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur(gs gsVar, gs gsVar2, ds dsVar) {
        super(gsVar2);
        this.w = gsVar;
        this.s = dsVar;
    }

    @Override // sx4
    public final i3b b() {
        return this.s;
    }

    @Override // sx4
    public final boolean c() {
        gs gsVar = this.w;
        if (gsVar.getInternalPopup().a()) {
            return true;
        }
        gsVar.f.m(xr.b(gsVar), xr.a(gsVar));
        return true;
    }
}
