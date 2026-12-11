// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj1 b;

    public /* synthetic */ ki1(fj1 fj1Var, byte b) {
        this.a = b;
        this.b = fj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fj1 fj1Var = this.b;
        switch (b) {
            case 0:
                fj1Var.getClass();
                ku2.u(null, 2131752219, m41.b0(fj1Var), R.raw.done, 36);
                break;
            default:
                fj1Var.Z0();
                break;
        }
    }
}
