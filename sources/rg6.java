// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg6 b;

    public /* synthetic */ rg6(tg6 tg6Var, byte b) {
        this.a = b;
        this.b = tg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gn8 gn8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        tg6 tg6Var = this.b;
        switch (b) {
            case 0:
                gn8 gn8Var2 = tg6Var.a;
                if (gn8Var2 != null) {
                    gn8Var2.e();
                    break;
                }
                break;
            default:
                nmb nmbVar = tg6Var.c;
                if (nmbVar != null && tg6Var.J0() && (gn8Var = tg6Var.a) != null && gn8Var.c == 0 && (launchActivity = LaunchActivity.I1) != null && Settings.canDrawOverlays(launchActivity)) {
                    nmbVar.S();
                    break;
                }
                break;
        }
    }
}
