// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh5 b;

    public /* synthetic */ i46(oh5 oh5Var, byte b) {
        this.a = b;
        this.b = oh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oh5 oh5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    oh5Var.run();
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    oh5Var.run();
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    oh5Var.run();
                    break;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                }
        }
    }
}
