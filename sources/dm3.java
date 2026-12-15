// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ fm3 b;
    public final /* synthetic */ qi7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ dm3(fm3 fm3Var, qi7 qi7Var, boolean z) {
        this.b = fm3Var;
        this.c = qi7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        qi7 qi7Var = this.c;
        fm3 fm3Var = this.b;
        switch (b) {
            case 0:
                fm3Var.b.presentFragment(z ? new FiltersSetupActivity() : new mj4(qi7Var, null));
                break;
            default:
                fm3Var.b.getMessagesController().X4(qi7Var, !z);
                break;
        }
    }

    public /* synthetic */ dm3(fm3 fm3Var, boolean z, qi7 qi7Var) {
        this.b = fm3Var;
        this.d = z;
        this.c = qi7Var;
    }
}
