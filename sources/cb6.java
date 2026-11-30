// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb6 b;

    public /* synthetic */ cb6(eb6 eb6Var, byte b) {
        this.a = b;
        this.b = eb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        og8 og8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        eb6 eb6Var = this.b;
        switch (b) {
            case 0:
                og8 og8Var2 = eb6Var.a;
                if (og8Var2 != null) {
                    og8Var2.e();
                    break;
                }
                break;
            default:
                cfb cfbVar = eb6Var.c;
                if (cfbVar != null && eb6Var.Q() && (og8Var = eb6Var.a) != null && og8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    cfbVar.S();
                    break;
                }
                break;
        }
    }
}
