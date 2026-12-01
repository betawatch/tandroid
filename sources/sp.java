// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sp extends uq4 {
    public final /* synthetic */ bq s;
    public final /* synthetic */ eq w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp(eq eqVar, eq eqVar2, bq bqVar) {
        super(eqVar2);
        this.w = eqVar;
        this.s = bqVar;
    }

    @Override // uq4
    public final opa b() {
        return this.s;
    }

    @Override // uq4
    public final boolean c() {
        eq eqVar = this.w;
        if (eqVar.getInternalPopup().a()) {
            return true;
        }
        eqVar.f.m(vp.b(eqVar), vp.a(eqVar));
        return true;
    }
}
