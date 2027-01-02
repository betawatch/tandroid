// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ib6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb6 b;

    public /* synthetic */ ib6(kb6 kb6Var, byte b) {
        this.a = b;
        this.b = kb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bh8 bh8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        kb6 kb6Var = this.b;
        switch (b) {
            case 0:
                bh8 bh8Var2 = kb6Var.a;
                if (bh8Var2 != null) {
                    bh8Var2.e();
                    break;
                }
                break;
            default:
                v9b v9bVar = kb6Var.c;
                if (v9bVar != null && kb6Var.K() && (bh8Var = kb6Var.a) != null && bh8Var.c == 0 && (launchActivity = LaunchActivity.N1) != null && Settings.canDrawOverlays(launchActivity)) {
                    v9bVar.S();
                    break;
                }
                break;
        }
    }
}
