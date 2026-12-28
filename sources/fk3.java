// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;
    public final /* synthetic */ ppb c;
    public final /* synthetic */ LaunchActivity d;

    public /* synthetic */ fk3(zm3 zm3Var, ppb ppbVar, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = zm3Var;
        this.c = ppbVar;
        this.d = launchActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        ppb ppbVar = this.c;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.l4(ppbVar, launchActivity);
                break;
            default:
                zm3Var.j4(ppbVar, launchActivity);
                break;
        }
    }
}
