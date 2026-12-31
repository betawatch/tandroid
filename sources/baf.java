// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class baf extends ad3 {
    public final /* synthetic */ paf F;

    public baf(paf pafVar) {
        this.F = pafVar;
    }

    @Override // ad3
    public final void O() {
        this.F.b.invalidate();
    }

    @Override // ad3
    public final void P(rc9 rc9Var) {
        this.F.b.invalidate();
    }

    @Override // ad3, ipa
    public final boolean q(rc9 rc9Var, rc9 rc9Var2, n59 n59Var, int i, int i2, int i3, int i4) {
        paf pafVar = this.F;
        yi8 yi8Var = pafVar.x1;
        qfb qfbVar = pafVar.Q1;
        if (qfbVar == null || rc9Var == rc9Var2 || rc9Var2.a != yi8Var || qfbVar.getParent() != yi8Var || pafVar.Q1.getVisibility() != 0) {
            return super.q(rc9Var, rc9Var2, n59Var, i, i2, i3, i4);
        }
        d(rc9Var);
        d(rc9Var2);
        return false;
    }
}
