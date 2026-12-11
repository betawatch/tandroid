// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r79 b;

    public /* synthetic */ m79(r79 r79Var, byte b) {
        this.a = b;
        this.b = r79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r79 r79Var = this.b;
        switch (b) {
            case 0:
                if (r79Var.h == null && r79Var.d != null && !r79Var.isFinished && r79Var.getParentActivity() != null) {
                    r79Var.h0(r79Var.d.H0(), 0.0f, true);
                    r79Var.h.setVisibility(4);
                    y04 y04Var = r79Var.y;
                    if (y04Var != null) {
                        y04Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                y04 y04Var2 = r79Var.y;
                if (y04Var2 != null) {
                    y04Var2.invalidate();
                }
                r79Var.o0();
                break;
            default:
                r79Var.m0();
                break;
        }
    }
}
