// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ke6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me6 b;

    public /* synthetic */ ke6(me6 me6Var, byte b) {
        this.a = b;
        this.b = me6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zk8 zk8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                zk8 zk8Var2 = me6Var.a;
                if (zk8Var2 != null) {
                    zk8Var2.e();
                    break;
                }
                break;
            default:
                ujb ujbVar = me6Var.c;
                if (ujbVar != null && me6Var.L() && (zk8Var = me6Var.a) != null && zk8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    ujbVar.S();
                    break;
                }
                break;
        }
    }
}
