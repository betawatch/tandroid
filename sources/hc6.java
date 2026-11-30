// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc6 b;

    public /* synthetic */ hc6(jc6 jc6Var, byte b) {
        this.a = b;
        this.b = jc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wh8 wh8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        jc6 jc6Var = this.b;
        switch (b) {
            case 0:
                wh8 wh8Var2 = jc6Var.a;
                if (wh8Var2 != null) {
                    wh8Var2.e();
                    break;
                }
                break;
            default:
                jgb jgbVar = jc6Var.c;
                if (jgbVar != null && jc6Var.P() && (wh8Var = jc6Var.a) != null && wh8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    jgbVar.S();
                    break;
                }
                break;
        }
    }
}
