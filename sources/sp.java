// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class sp extends tq4 {
    public final /* synthetic */ bq s;
    public final /* synthetic */ eq w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp(eq eqVar, eq eqVar2, bq bqVar) {
        super(eqVar2);
        this.w = eqVar;
        this.s = bqVar;
    }

    @Override // tq4
    public final ppa b() {
        return this.s;
    }

    @Override // tq4
    public final boolean c() {
        eq eqVar = this.w;
        if (eqVar.getInternalPopup().a()) {
            return true;
        }
        eqVar.f.m(vp.b(eqVar), vp.a(eqVar));
        return true;
    }
}
