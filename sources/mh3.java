// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;
    public final /* synthetic */ efb c;
    public final /* synthetic */ LaunchActivity d;

    public /* synthetic */ mh3(dk3 dk3Var, efb efbVar, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = dk3Var;
        this.c = efbVar;
        this.d = launchActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        efb efbVar = this.c;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.l4(efbVar, launchActivity);
                break;
            default:
                dk3Var.j4(efbVar, launchActivity);
                break;
        }
    }
}
