// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ wj3 b;
    public final /* synthetic */ ke7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ uj3(wj3 wj3Var, ke7 ke7Var, boolean z) {
        this.b = wj3Var;
        this.c = ke7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        ke7 ke7Var = this.c;
        wj3 wj3Var = this.b;
        switch (b) {
            case 0:
                wj3Var.b.presentFragment(z ? new FiltersSetupActivity() : new qg4(ke7Var, null));
                break;
            default:
                wj3Var.b.getMessagesController().W4(ke7Var, !z);
                break;
        }
    }

    public /* synthetic */ uj3(wj3 wj3Var, boolean z, ke7 ke7Var) {
        this.b = wj3Var;
        this.d = z;
        this.c = ke7Var;
    }
}
