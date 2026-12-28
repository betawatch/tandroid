// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ qm3 b;
    public final /* synthetic */ ni7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ om3(qm3 qm3Var, ni7 ni7Var, boolean z) {
        this.b = qm3Var;
        this.c = ni7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        ni7 ni7Var = this.c;
        qm3 qm3Var = this.b;
        switch (b) {
            case 0:
                qm3Var.b.presentFragment(z ? new FiltersSetupActivity() : new hk4(ni7Var, null));
                break;
            default:
                qm3Var.b.getMessagesController().d5(ni7Var, !z);
                break;
        }
    }

    public /* synthetic */ om3(qm3 qm3Var, boolean z, ni7 ni7Var) {
        this.b = qm3Var;
        this.d = z;
        this.c = ni7Var;
    }
}
