// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ em3 b;
    public final /* synthetic */ ni7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ cm3(em3 em3Var, ni7 ni7Var, boolean z) {
        this.b = em3Var;
        this.c = ni7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        ni7 ni7Var = this.c;
        em3 em3Var = this.b;
        switch (b) {
            case 0:
                em3Var.b.presentFragment(z ? new FiltersSetupActivity() : new kj4(ni7Var, null));
                break;
            default:
                em3Var.b.getMessagesController().X4(ni7Var, !z);
                break;
        }
    }

    public /* synthetic */ cm3(em3 em3Var, boolean z, ni7 ni7Var) {
        this.b = em3Var;
        this.d = z;
        this.c = ni7Var;
    }
}
