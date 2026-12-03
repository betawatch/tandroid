// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gl3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ il3 b;
    public final /* synthetic */ fg7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ gl3(il3 il3Var, fg7 fg7Var, boolean z) {
        this.b = il3Var;
        this.c = fg7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        fg7 fg7Var = this.c;
        il3 il3Var = this.b;
        switch (b) {
            case 0:
                il3Var.b.presentFragment(z ? new FiltersSetupActivity() : new hi4(fg7Var, null));
                break;
            default:
                il3Var.b.getMessagesController().V4(fg7Var, !z);
                break;
        }
    }

    public /* synthetic */ gl3(il3 il3Var, boolean z, fg7 fg7Var) {
        this.b = il3Var;
        this.d = z;
        this.c = fg7Var;
    }
}
