// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rl3 b;
    public final /* synthetic */ qh7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ pl3(rl3 rl3Var, qh7 qh7Var, boolean z) {
        this.b = rl3Var;
        this.c = qh7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        qh7 qh7Var = this.c;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.b.presentFragment(z ? new FiltersSetupActivity() : new yi4(qh7Var, null));
                break;
            default:
                rl3Var.b.getMessagesController().X4(qh7Var, !z);
                break;
        }
    }

    public /* synthetic */ pl3(rl3 rl3Var, boolean z, qh7 qh7Var) {
        this.b = rl3Var;
        this.d = z;
        this.c = qh7Var;
    }
}
