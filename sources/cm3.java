// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ em3 b;
    public final /* synthetic */ vj7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ cm3(em3 em3Var, vj7 vj7Var, boolean z) {
        this.b = em3Var;
        this.c = vj7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        vj7 vj7Var = this.c;
        em3 em3Var = this.b;
        switch (b) {
            case 0:
                em3Var.b.presentFragment(z ? new FiltersSetupActivity() : new kj4(vj7Var, null));
                break;
            default:
                em3Var.b.getMessagesController().Z4(vj7Var, !z);
                break;
        }
    }

    public /* synthetic */ cm3(em3 em3Var, boolean z, vj7 vj7Var) {
        this.b = em3Var;
        this.d = z;
        this.c = vj7Var;
    }
}
