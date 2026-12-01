// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tj5 b;

    public /* synthetic */ d36(tj5 tj5Var, byte b) {
        this.a = b;
        this.b = tj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tj5 tj5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    tj5Var.run();
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    tj5Var.run();
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    tj5Var.run();
                    break;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                }
        }
    }
}
