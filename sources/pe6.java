// default package

import android.provider.Settings;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class pe6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re6 b;

    public /* synthetic */ pe6(re6 re6Var, byte b) {
        this.a = b;
        this.b = re6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl8 gl8Var;
        LaunchActivity launchActivity;
        byte b = this.a;
        re6 re6Var = this.b;
        switch (b) {
            case 0:
                gl8 gl8Var2 = re6Var.a;
                if (gl8Var2 != null) {
                    gl8Var2.e();
                    break;
                }
                break;
            default:
                dkb dkbVar = re6Var.c;
                if (dkbVar != null && re6Var.U() && (gl8Var = re6Var.a) != null && gl8Var.c == 0 && (launchActivity = LaunchActivity.H1) != null && Settings.canDrawOverlays(launchActivity)) {
                    dkbVar.S();
                    break;
                }
                break;
        }
    }
}
