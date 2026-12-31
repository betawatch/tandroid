// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;

    public /* synthetic */ c96(i96 i96Var, byte b) {
        this.a = b;
        this.b = i96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                j4h.u(i96Var.getParentActivity(), rf6.M0(2131745685, null));
                break;
            case 1:
                i96Var.r.d.requestFocus();
                pm.J3(i96Var.r.d);
                break;
            default:
                i96Var.r.d.clearFocus();
                pm.x1(i96Var.r.d);
                break;
        }
    }
}
