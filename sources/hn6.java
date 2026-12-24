// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn6 b;

    public /* synthetic */ hn6(jn6 jn6Var, byte b) {
        this.a = b;
        this.b = jn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lv8 lv8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        jn6 jn6Var = this.b;
        switch (b) {
            case 0:
                lv8 lv8Var2 = jn6Var.a;
                if (lv8Var2 != null) {
                    lv8Var2.e();
                    break;
                }
                break;
            default:
                lwb lwbVar = jn6Var.c;
                if (lwbVar != null && jn6Var.R() && (lv8Var = jn6Var.a) != null && lv8Var.c == 0 && (launchActivity = LaunchActivity.O1) != null && Settings.canDrawOverlays(launchActivity)) {
                    lwbVar.S();
                    break;
                }
                break;
        }
    }
}
