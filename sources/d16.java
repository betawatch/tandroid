// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh5 b;

    public /* synthetic */ d16(sh5 sh5Var, byte b) {
        this.a = b;
        this.b = sh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sh5 sh5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    sh5Var.run();
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    sh5Var.run();
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    sh5Var.run();
                    break;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
        }
    }
}
