// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ae6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce6 b;

    public /* synthetic */ ae6(ce6 ce6Var, byte b) {
        this.a = b;
        this.b = ce6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sj8 sj8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        ce6 ce6Var = this.b;
        switch (b) {
            case 0:
                sj8 sj8Var2 = ce6Var.a;
                if (sj8Var2 != null) {
                    sj8Var2.e();
                    break;
                }
                break;
            default:
                hib hibVar = ce6Var.c;
                if (hibVar != null && ce6Var.N() && (sj8Var = ce6Var.a) != null && sj8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    hibVar.S();
                    break;
                }
                break;
        }
    }
}
