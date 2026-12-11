// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b76 b;

    public /* synthetic */ l56(b76 b76Var, byte b) {
        this.a = b;
        this.b = b76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b76 b76Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    b76Var.run();
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.D1;
                try {
                    b76Var.run();
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.D1;
                try {
                    b76Var.run();
                    break;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                }
        }
    }
}
