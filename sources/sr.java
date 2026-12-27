// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sr extends mx4 {
    public final /* synthetic */ bs s;
    public final /* synthetic */ es w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr(es esVar, es esVar2, bs bsVar) {
        super(esVar2);
        this.w = esVar;
        this.s = bsVar;
    }

    @Override // mx4
    public final a3b b() {
        return this.s;
    }

    @Override // mx4
    public final boolean c() {
        es esVar = this.w;
        if (esVar.getInternalPopup().a()) {
            return true;
        }
        esVar.f.m(vr.b(esVar), vr.a(esVar));
        return true;
    }
}
