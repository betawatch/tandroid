// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;
    public final /* synthetic */ wrb c;
    public final /* synthetic */ LaunchActivity d;

    public /* synthetic */ gk3(an3 an3Var, wrb wrbVar, LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = an3Var;
        this.c = wrbVar;
        this.d = launchActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.d;
        wrb wrbVar = this.c;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.l4(wrbVar, launchActivity);
                break;
            default:
                an3Var.j4(wrbVar, launchActivity);
                break;
        }
    }
}
