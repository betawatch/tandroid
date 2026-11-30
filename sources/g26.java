// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qi5 b;

    public /* synthetic */ g26(qi5 qi5Var, byte b) {
        this.a = b;
        this.b = qi5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qi5 qi5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    qi5Var.run();
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    qi5Var.run();
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    qi5Var.run();
                    break;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
        }
    }
}
