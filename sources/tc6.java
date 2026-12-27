// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc6 b;

    public /* synthetic */ tc6(hc6 hc6Var, byte b) {
        this.a = b;
        this.b = hc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hc6 hc6Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    hc6Var.run();
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    hc6Var.run();
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    hc6Var.run();
                    break;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
        }
    }
}
