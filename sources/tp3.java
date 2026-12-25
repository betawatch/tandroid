// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ vp3 b;
    public final /* synthetic */ ip7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ tp3(vp3 vp3Var, ip7 ip7Var, boolean z) {
        this.b = vp3Var;
        this.c = ip7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        ip7 ip7Var = this.c;
        vp3 vp3Var = this.b;
        switch (b) {
            case 0:
                vp3Var.b.presentFragment(z ? new FiltersSetupActivity() : new eo4(ip7Var, null));
                break;
            default:
                vp3Var.b.getMessagesController().c5(ip7Var, !z);
                break;
        }
    }

    public /* synthetic */ tp3(vp3 vp3Var, boolean z, ip7 ip7Var) {
        this.b = vp3Var;
        this.d = z;
        this.c = ip7Var;
    }
}
