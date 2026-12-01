// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uj5 b;

    public /* synthetic */ e36(uj5 uj5Var, byte b) {
        this.a = b;
        this.b = uj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uj5 uj5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    uj5Var.run();
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    uj5Var.run();
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    uj5Var.run();
                    break;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                }
        }
    }
}
