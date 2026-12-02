// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
