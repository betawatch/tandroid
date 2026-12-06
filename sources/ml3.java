// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ol3 b;
    public final /* synthetic */ wg7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ml3(ol3 ol3Var, wg7 wg7Var, boolean z) {
        this.b = ol3Var;
        this.c = wg7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        wg7 wg7Var = this.c;
        ol3 ol3Var = this.b;
        switch (b) {
            case 0:
                ol3Var.b.presentFragment(z ? new FiltersSetupActivity() : new vi4(wg7Var, null));
                break;
            default:
                ol3Var.b.getMessagesController().X4(wg7Var, !z);
                break;
        }
    }

    public /* synthetic */ ml3(ol3 ol3Var, boolean z, wg7 wg7Var) {
        this.b = ol3Var;
        this.d = z;
        this.c = wg7Var;
    }
}
