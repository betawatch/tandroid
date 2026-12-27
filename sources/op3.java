// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ qp3 b;
    public final /* synthetic */ qp7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ op3(qp3 qp3Var, qp7 qp7Var, boolean z) {
        this.b = qp3Var;
        this.c = qp7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        qp7 qp7Var = this.c;
        qp3 qp3Var = this.b;
        switch (b) {
            case 0:
                qp3Var.b.presentFragment(z ? new FiltersSetupActivity() : new zn4(qp7Var, null));
                break;
            default:
                qp3Var.b.getMessagesController().d5(qp7Var, !z);
                break;
        }
    }

    public /* synthetic */ op3(qp3 qp3Var, boolean z, qp7 qp7Var) {
        this.b = qp3Var;
        this.d = z;
        this.c = qp7Var;
    }
}
