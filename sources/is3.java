// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class is3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os3 b;

    public /* synthetic */ is3(os3 os3Var, byte b) {
        this.a = b;
        this.b = os3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        os3 os3Var = this.b;
        switch (b) {
            case 0:
                os3Var.b();
                break;
            case 1:
                os3Var.e = false;
                ls3 ls3Var = os3Var.s;
                if (ls3Var != null) {
                    ls3Var.a(true);
                    os3Var.s = null;
                }
                ns3 ns3Var = os3Var.n;
                if (ns3Var != null) {
                    ns3Var.a();
                }
                os3Var.c = false;
                os3Var.d();
                break;
            default:
                if (os3Var.c && os3Var.r != null) {
                    os3Var.n.b(R.raw.error, 3500, jh6.N0("VideoConvertFail"));
                    os3Var.c = false;
                    os3Var.d();
                    break;
                }
                break;
        }
    }
}
