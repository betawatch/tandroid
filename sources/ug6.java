// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        jn8 jn8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                jn8 jn8Var2 = wg6Var.a;
                if (jn8Var2 != null) {
                    jn8Var2.e();
                    break;
                }
                break;
            default:
                smb smbVar = wg6Var.c;
                if (smbVar != null && wg6Var.J0() && (jn8Var = wg6Var.a) != null && jn8Var.c == 0 && (launchActivity = LaunchActivity.I1) != null && Settings.canDrawOverlays(launchActivity)) {
                    smbVar.S();
                    break;
                }
                break;
        }
    }
}
