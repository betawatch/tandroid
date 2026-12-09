// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g76 b;

    public /* synthetic */ t56(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    g76Var.run();
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    g76Var.run();
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    g76Var.run();
                    break;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
        }
    }
}
