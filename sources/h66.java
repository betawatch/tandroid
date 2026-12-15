// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x76 b;

    public /* synthetic */ h66(x76 x76Var, byte b) {
        this.a = b;
        this.b = x76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x76 x76Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    x76Var.run();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.D1;
                try {
                    x76Var.run();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.D1;
                try {
                    x76Var.run();
                    break;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
        }
    }
}
