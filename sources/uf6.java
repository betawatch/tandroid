// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf6 b;

    public /* synthetic */ uf6(wf6 wf6Var, byte b) {
        this.a = b;
        this.b = wf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nm8 nm8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        wf6 wf6Var = this.b;
        switch (b) {
            case 0:
                nm8 nm8Var2 = wf6Var.a;
                if (nm8Var2 != null) {
                    nm8Var2.e();
                    break;
                }
                break;
            default:
                zkb zkbVar = wf6Var.c;
                if (zkbVar != null && wf6Var.U() && (nm8Var = wf6Var.a) != null && nm8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    zkbVar.S();
                    break;
                }
                break;
        }
    }
}
