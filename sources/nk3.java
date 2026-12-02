// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pk3 b;
    public final /* synthetic */ lf7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ nk3(pk3 pk3Var, lf7 lf7Var, boolean z) {
        this.b = pk3Var;
        this.c = lf7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        lf7 lf7Var = this.c;
        pk3 pk3Var = this.b;
        switch (b) {
            case 0:
                pk3Var.b.presentFragment(z ? new FiltersSetupActivity() : new lh4(lf7Var, null));
                break;
            default:
                pk3Var.b.getMessagesController().W4(lf7Var, !z);
                break;
        }
    }

    public /* synthetic */ nk3(pk3 pk3Var, boolean z, lf7 lf7Var) {
        this.b = pk3Var;
        this.d = z;
        this.c = lf7Var;
    }
}
