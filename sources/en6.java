// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class en6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gn6 b;

    public /* synthetic */ en6(gn6 gn6Var, byte b) {
        this.a = b;
        this.b = gn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lu8 lu8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        gn6 gn6Var = this.b;
        switch (b) {
            case 0:
                lu8 lu8Var2 = gn6Var.a;
                if (lu8Var2 != null) {
                    lu8Var2.e();
                    break;
                }
                break;
            default:
                nvb nvbVar = gn6Var.c;
                if (nvbVar != null && gn6Var.R() && (lu8Var = gn6Var.a) != null && lu8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    nvbVar.S();
                    break;
                }
                break;
        }
    }
}
