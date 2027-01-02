// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class daf extends wb3 {
    public final /* synthetic */ qaf F;

    public daf(qaf qafVar) {
        this.F = qafVar;
    }

    @Override // wb3
    public final void O() {
        this.F.b.invalidate();
    }

    @Override // wb3
    public final void P(z89 z89Var) {
        this.F.b.invalidate();
    }

    @Override // wb3, lka
    public final boolean q(z89 z89Var, z89 z89Var2, a29 a29Var, int i, int i2, int i3, int i4) {
        qaf qafVar = this.F;
        eg8 eg8Var = qafVar.x1;
        hab habVar = qafVar.Q1;
        if (habVar == null || z89Var == z89Var2 || z89Var2.a != eg8Var || habVar.getParent() != eg8Var || qafVar.Q1.getVisibility() != 0) {
            return super.q(z89Var, z89Var2, a29Var, i, i2, i3, i4);
        }
        d(z89Var);
        d(z89Var2);
        return false;
    }
}
