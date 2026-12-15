// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d86 b;

    public /* synthetic */ m66(d86 d86Var, byte b) {
        this.a = b;
        this.b = d86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d86 d86Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                try {
                    d86Var.run();
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.D1;
                try {
                    d86Var.run();
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.D1;
                try {
                    d86Var.run();
                    break;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
        }
    }
}
