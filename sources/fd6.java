// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd6 b;

    public /* synthetic */ fd6(hd6 hd6Var, byte b) {
        this.a = b;
        this.b = hd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aj8 aj8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        hd6 hd6Var = this.b;
        switch (b) {
            case 0:
                aj8 aj8Var2 = hd6Var.a;
                if (aj8Var2 != null) {
                    aj8Var2.e();
                    break;
                }
                break;
            default:
                nhb nhbVar = hd6Var.c;
                if (nhbVar != null && hd6Var.M() && (aj8Var = hd6Var.a) != null && aj8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    nhbVar.S();
                    break;
                }
                break;
        }
    }
}
