// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lq extends yr4 {
    public final /* synthetic */ uq s;
    public final /* synthetic */ xq w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq(xq xqVar, xq xqVar2, uq uqVar) {
        super(xqVar2);
        this.w = xqVar;
        this.s = uqVar;
    }

    @Override // yr4
    public final yra b() {
        return this.s;
    }

    @Override // yr4
    public final boolean c() {
        xq xqVar = this.w;
        if (xqVar.getInternalPopup().a()) {
            return true;
        }
        xqVar.f.m(oq.b(xqVar), oq.a(xqVar));
        return true;
    }
}
