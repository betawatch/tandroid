// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ sl3 b;
    public final /* synthetic */ di7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ql3(sl3 sl3Var, di7 di7Var, boolean z) {
        this.b = sl3Var;
        this.c = di7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        di7 di7Var = this.c;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.b.presentFragment(z ? new FiltersSetupActivity() : new zi4(di7Var, null));
                break;
            default:
                sl3Var.b.getMessagesController().X4(di7Var, !z);
                break;
        }
    }

    public /* synthetic */ ql3(sl3 sl3Var, boolean z, di7 di7Var) {
        this.b = sl3Var;
        this.d = z;
        this.c = di7Var;
    }
}
