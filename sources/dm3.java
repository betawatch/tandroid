// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ fm3 b;
    public final /* synthetic */ ri7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ dm3(fm3 fm3Var, ri7 ri7Var, boolean z) {
        this.b = fm3Var;
        this.c = ri7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        ri7 ri7Var = this.c;
        fm3 fm3Var = this.b;
        switch (b) {
            case 0:
                fm3Var.b.presentFragment(z ? new FiltersSetupActivity() : new nj4(ri7Var, null));
                break;
            default:
                fm3Var.b.getMessagesController().X4(ri7Var, !z);
                break;
        }
    }

    public /* synthetic */ dm3(fm3 fm3Var, boolean z, ri7 ri7Var) {
        this.b = fm3Var;
        this.d = z;
        this.c = ri7Var;
    }
}
