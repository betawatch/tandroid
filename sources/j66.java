// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z76 b;

    public /* synthetic */ j66(z76 z76Var, byte b) {
        this.a = b;
        this.b = z76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    z76Var.run();
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.D1;
                try {
                    z76Var.run();
                    break;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.D1;
                try {
                    z76Var.run();
                    break;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                }
        }
    }
}
