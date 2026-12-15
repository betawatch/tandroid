// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug6 b;

    public /* synthetic */ sg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hn8 hn8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                hn8 hn8Var2 = ug6Var.a;
                if (hn8Var2 != null) {
                    hn8Var2.e();
                    break;
                }
                break;
            default:
                qmb qmbVar = ug6Var.c;
                if (qmbVar != null && ug6Var.J0() && (hn8Var = ug6Var.a) != null && hn8Var.c == 0 && (launchActivity = LaunchActivity.I1) != null && Settings.canDrawOverlays(launchActivity)) {
                    qmbVar.S();
                    break;
                }
                break;
        }
    }
}
