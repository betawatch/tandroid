// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class tf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf6 b;

    public /* synthetic */ tf6(vf6 vf6Var, byte b) {
        this.a = b;
        this.b = vf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dm8 dm8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        vf6 vf6Var = this.b;
        switch (b) {
            case 0:
                dm8 dm8Var2 = vf6Var.a;
                if (dm8Var2 != null) {
                    dm8Var2.e();
                    break;
                }
                break;
            default:
                ukb ukbVar = vf6Var.c;
                if (ukbVar != null && vf6Var.S() && (dm8Var = vf6Var.a) != null && dm8Var.c == 0 && (launchActivity = LaunchActivity.I1) != null && Settings.canDrawOverlays(launchActivity)) {
                    ukbVar.S();
                    break;
                }
                break;
        }
    }
}
