// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;

    public /* synthetic */ gh6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zo8 zo8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                zo8 zo8Var2 = ih6Var.a;
                if (zo8Var2 != null) {
                    zo8Var2.e();
                    break;
                }
                break;
            default:
                qob qobVar = ih6Var.c;
                if (qobVar != null && ih6Var.P() && (zo8Var = ih6Var.a) != null && zo8Var.c == 0 && (launchActivity = LaunchActivity.L1) != null && Settings.canDrawOverlays(launchActivity)) {
                    qobVar.S();
                    break;
                }
                break;
        }
    }
}
