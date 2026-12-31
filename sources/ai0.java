// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ai0 implements zh0 {
    public final /* synthetic */ pna a;

    public ai0(pna pnaVar) {
        this.a = pnaVar;
    }

    @Override // zh0
    public final void a(gt2 gt2Var) {
        boolean d = gt2Var.d();
        pna pnaVar = this.a;
        if (d) {
            pnaVar.j(null, pnaVar.E);
            return;
        }
        ina inaVar = pnaVar.u;
        if (inaVar != null) {
            ((d55) inaVar.b).onConnectionFailed(gt2Var);
        }
    }
}
