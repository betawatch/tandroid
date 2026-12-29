// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rm3 b;
    public final /* synthetic */ sj7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ pm3(rm3 rm3Var, sj7 sj7Var, boolean z) {
        this.b = rm3Var;
        this.c = sj7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        sj7 sj7Var = this.c;
        rm3 rm3Var = this.b;
        switch (b) {
            case 0:
                rm3Var.b.presentFragment(z ? new FiltersSetupActivity() : new ik4(sj7Var, null));
                break;
            default:
                rm3Var.b.getMessagesController().b5(sj7Var, !z);
                break;
        }
    }

    public /* synthetic */ pm3(rm3 rm3Var, boolean z, sj7 sj7Var) {
        this.b = rm3Var;
        this.d = z;
        this.c = sj7Var;
    }
}
