// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg6 b;

    public /* synthetic */ pg6(rg6 rg6Var, byte b) {
        this.a = b;
        this.b = rg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dn8 dn8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        rg6 rg6Var = this.b;
        switch (b) {
            case 0:
                dn8 dn8Var2 = rg6Var.a;
                if (dn8Var2 != null) {
                    dn8Var2.e();
                    break;
                }
                break;
            default:
                gmb gmbVar = rg6Var.c;
                if (gmbVar != null && rg6Var.J0() && (dn8Var = rg6Var.a) != null && dn8Var.c == 0 && (launchActivity = LaunchActivity.I1) != null && Settings.canDrawOverlays(launchActivity)) {
                    gmbVar.S();
                    break;
                }
                break;
        }
    }
}
