// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb6 b;

    public /* synthetic */ rb6(xb6 xb6Var, byte b) {
        this.a = b;
        this.b = xb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xb6 xb6Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                try {
                    xb6Var.run();
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.G1;
                try {
                    xb6Var.run();
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.G1;
                try {
                    xb6Var.run();
                    break;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                }
        }
    }
}
