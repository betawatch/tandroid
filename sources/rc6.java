// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc6 b;

    public /* synthetic */ rc6(fc6 fc6Var, byte b) {
        this.a = b;
        this.b = fc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fc6 fc6Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    fc6Var.run();
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    fc6Var.run();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    fc6Var.run();
                    break;
                } catch (Exception e3) {
                    lk4.g(e3, true);
                }
        }
    }
}
