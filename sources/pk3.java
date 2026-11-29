// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rk3 b;
    public final /* synthetic */ ee7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ pk3(rk3 rk3Var, ee7 ee7Var, boolean z) {
        this.b = rk3Var;
        this.c = ee7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        ee7 ee7Var = this.c;
        rk3 rk3Var = this.b;
        switch (b) {
            case 0:
                rk3Var.b.presentFragment(z ? new FiltersSetupActivity() : new rg4(ee7Var, null));
                break;
            default:
                rk3Var.b.getMessagesController().X4(ee7Var, !z);
                break;
        }
    }

    public /* synthetic */ pk3(rk3 rk3Var, boolean z, ee7 ee7Var) {
        this.b = rk3Var;
        this.d = z;
        this.c = ee7Var;
    }
}
