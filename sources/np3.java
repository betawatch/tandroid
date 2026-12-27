// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pp3 b;
    public final /* synthetic */ cp7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ np3(pp3 pp3Var, cp7 cp7Var, boolean z) {
        this.b = pp3Var;
        this.c = cp7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        cp7 cp7Var = this.c;
        pp3 pp3Var = this.b;
        switch (b) {
            case 0:
                pp3Var.b.presentFragment(z ? new FiltersSetupActivity() : new yn4(cp7Var, null));
                break;
            default:
                pp3Var.b.getMessagesController().d5(cp7Var, !z);
                break;
        }
    }

    public /* synthetic */ np3(pp3 pp3Var, boolean z, cp7 cp7Var) {
        this.b = pp3Var;
        this.d = z;
        this.c = cp7Var;
    }
}
