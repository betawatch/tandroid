// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux4 b;
    public final /* synthetic */ wx4 c;

    public /* synthetic */ sx4(ux4 ux4Var, wx4 wx4Var, byte b) {
        this.a = b;
        this.b = ux4Var;
        this.c = wx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wx4 wx4Var = this.c;
        ux4 ux4Var = this.b;
        switch (b) {
            case 0:
                cv cvVar = ux4Var.c.d;
                cvVar.getClass();
                int T = RecyclerView.T(wx4Var);
                if (T != -1) {
                    rf9 rf9Var = cvVar.U0;
                    if (rf9Var == null) {
                        sf9 sf9Var = cvVar.V0;
                        if (sf9Var != null) {
                            sf9Var.g(0.0f, 0.0f, T, wx4Var);
                            break;
                        }
                    } else {
                        rf9Var.c(T, wx4Var);
                        break;
                    }
                }
                break;
            default:
                cv cvVar2 = ux4Var.c.d;
                cvVar2.getClass();
                int T2 = RecyclerView.T(wx4Var);
                if (T2 != -1) {
                    tf9 tf9Var = cvVar2.W0;
                    if (tf9Var == null) {
                        uf9 uf9Var = cvVar2.X0;
                        if (uf9Var != null) {
                            uf9Var.g(0.0f, 0.0f, T2, wx4Var);
                            break;
                        }
                    } else {
                        tf9Var.c(T2, wx4Var);
                        break;
                    }
                }
                break;
        }
    }
}
