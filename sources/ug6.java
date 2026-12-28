// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ug6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg6 b;

    public /* synthetic */ ug6(wg6 wg6Var, byte b) {
        this.a = b;
        this.b = wg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xm8 xm8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                xm8 xm8Var2 = wg6Var.a;
                if (xm8Var2 != null) {
                    xm8Var2.e();
                    break;
                }
                break;
            default:
                qkb qkbVar = wg6Var.c;
                if (qkbVar != null && wg6Var.H() && (xm8Var = wg6Var.a) != null && xm8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    qkbVar.S();
                    break;
                }
                break;
        }
    }
}
