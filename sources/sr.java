// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sr extends lx4 {
    public final /* synthetic */ bs s;
    public final /* synthetic */ es w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr(es esVar, es esVar2, bs bsVar) {
        super(esVar2);
        this.w = esVar;
        this.s = bsVar;
    }

    @Override // lx4
    public final b2b b() {
        return this.s;
    }

    @Override // lx4
    public final boolean c() {
        es esVar = this.w;
        if (esVar.getInternalPopup().a()) {
            return true;
        }
        esVar.f.m(vr.b(esVar), vr.a(esVar));
        return true;
    }
}
