// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ fm3 b;
    public final /* synthetic */ ti7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ dm3(fm3 fm3Var, ti7 ti7Var, boolean z) {
        this.b = fm3Var;
        this.c = ti7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        ti7 ti7Var = this.c;
        fm3 fm3Var = this.b;
        switch (b) {
            case 0:
                fm3Var.b.presentFragment(z ? new FiltersSetupActivity() : new nj4(ti7Var, null));
                break;
            default:
                fm3Var.b.getMessagesController().X4(ti7Var, !z);
                break;
        }
    }

    public /* synthetic */ dm3(fm3 fm3Var, boolean z, ti7 ti7Var) {
        this.b = fm3Var;
        this.d = z;
        this.c = ti7Var;
    }
}
