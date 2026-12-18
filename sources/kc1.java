// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc1 implements ey3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc1 b;

    public /* synthetic */ kc1(qc1 qc1Var, byte b) {
        this.a = b;
        this.b = qc1Var;
    }

    @Override // ey3
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        qc1 qc1Var = this.b;
        switch (b) {
            case 0:
                qc1Var.g0 = qc1Var.S ? f / 500.0f : 1.0f - (f / 500.0f);
                qc1Var.fragmentView.invalidate();
                break;
            default:
                qc1Var.J = f / 500.0f;
                qc1Var.fragmentView.invalidate();
                break;
        }
    }
}
