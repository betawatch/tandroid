// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class kd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md6 b;

    public /* synthetic */ kd6(md6 md6Var, byte b) {
        this.a = b;
        this.b = md6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vj8 vj8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        md6 md6Var = this.b;
        switch (b) {
            case 0:
                vj8 vj8Var2 = md6Var.a;
                if (vj8Var2 != null) {
                    vj8Var2.e();
                    break;
                }
                break;
            default:
                efb efbVar = md6Var.c;
                if (efbVar != null && md6Var.P() && (vj8Var = md6Var.a) != null && vj8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    efbVar.S();
                    break;
                }
                break;
        }
    }
}
