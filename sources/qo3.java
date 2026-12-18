// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ so3 b;
    public final /* synthetic */ ko7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ qo3(so3 so3Var, ko7 ko7Var, boolean z) {
        this.b = so3Var;
        this.c = ko7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        ko7 ko7Var = this.c;
        so3 so3Var = this.b;
        switch (b) {
            case 0:
                so3Var.b.presentFragment(z ? new FiltersSetupActivity() : new bn4(ko7Var, null));
                break;
            default:
                so3Var.b.getMessagesController().X4(ko7Var, !z);
                break;
        }
    }

    public /* synthetic */ qo3(so3 so3Var, boolean z, ko7 ko7Var) {
        this.b = so3Var;
        this.d = z;
        this.c = ko7Var;
    }
}
