// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
