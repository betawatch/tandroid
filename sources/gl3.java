// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gl3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ il3 b;
    public final /* synthetic */ qg7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ gl3(il3 il3Var, qg7 qg7Var, boolean z) {
        this.b = il3Var;
        this.c = qg7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        qg7 qg7Var = this.c;
        il3 il3Var = this.b;
        switch (b) {
            case 0:
                il3Var.b.presentFragment(z ? new FiltersSetupActivity() : new ri4(qg7Var, null));
                break;
            default:
                il3Var.b.getMessagesController().X4(qg7Var, !z);
                break;
        }
    }

    public /* synthetic */ gl3(il3 il3Var, boolean z, qg7 qg7Var) {
        this.b = il3Var;
        this.d = z;
        this.c = qg7Var;
    }
}
