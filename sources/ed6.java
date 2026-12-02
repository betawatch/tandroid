// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ed6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd6 b;

    public /* synthetic */ ed6(gd6 gd6Var, byte b) {
        this.a = b;
        this.b = gd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cj8 cj8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        gd6 gd6Var = this.b;
        switch (b) {
            case 0:
                cj8 cj8Var2 = gd6Var.a;
                if (cj8Var2 != null) {
                    cj8Var2.e();
                    break;
                }
                break;
            default:
                ohb ohbVar = gd6Var.c;
                if (ohbVar != null && gd6Var.M() && (cj8Var = gd6Var.a) != null && cj8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    ohbVar.S();
                    break;
                }
                break;
        }
    }
}
