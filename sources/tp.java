// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tp extends sp4 {
    public final /* synthetic */ cq s;
    public final /* synthetic */ fq w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp(fq fqVar, fq fqVar2, cq cqVar) {
        super(fqVar2);
        this.w = fqVar;
        this.s = cqVar;
    }

    @Override // sp4
    public final ana b() {
        return this.s;
    }

    @Override // sp4
    public final boolean c() {
        fq fqVar = this.w;
        if (fqVar.getInternalPopup().a()) {
            return true;
        }
        fqVar.f.l(wp.b(fqVar), wp.a(fqVar));
        return true;
    }
}
