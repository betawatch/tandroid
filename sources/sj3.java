// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ uj3 b;
    public final /* synthetic */ id7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ sj3(uj3 uj3Var, id7 id7Var, boolean z) {
        this.b = uj3Var;
        this.c = id7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        id7 id7Var = this.c;
        uj3 uj3Var = this.b;
        switch (b) {
            case 0:
                uj3Var.b.presentFragment(z ? new FiltersSetupActivity() : new kg4(id7Var, null));
                break;
            default:
                uj3Var.b.getMessagesController().W4(id7Var, !z);
                break;
        }
    }

    public /* synthetic */ sj3(uj3 uj3Var, boolean z, id7 id7Var) {
        this.b = uj3Var;
        this.d = z;
        this.c = id7Var;
    }
}
