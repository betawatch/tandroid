// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class an6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn6 b;

    public /* synthetic */ an6(cn6 cn6Var, byte b) {
        this.a = b;
        this.b = cn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hv8 hv8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        cn6 cn6Var = this.b;
        switch (b) {
            case 0:
                hv8 hv8Var2 = cn6Var.a;
                if (hv8Var2 != null) {
                    hv8Var2.e();
                    break;
                }
                break;
            default:
                ewb ewbVar = cn6Var.c;
                if (ewbVar != null && cn6Var.L() && (hv8Var = cn6Var.a) != null && hv8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    ewbVar.S();
                    break;
                }
                break;
        }
    }
}
