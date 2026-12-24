// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by4 b;
    public final /* synthetic */ dy4 c;

    public /* synthetic */ ay4(by4 by4Var, dy4 dy4Var, byte b) {
        this.a = b;
        this.b = by4Var;
        this.c = dy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dy4 dy4Var = this.c;
        by4 by4Var = this.b;
        switch (b) {
            case 0:
                cv cvVar = by4Var.c.d;
                cvVar.getClass();
                int U = RecyclerView.U(dy4Var);
                if (U != -1) {
                    ph9 ph9Var = cvVar.U0;
                    if (ph9Var == null) {
                        qh9 qh9Var = cvVar.V0;
                        if (qh9Var != null) {
                            qh9Var.f(0.0f, 0.0f, U, dy4Var);
                            break;
                        }
                    } else {
                        ph9Var.e(U, dy4Var);
                        break;
                    }
                }
                break;
            default:
                cv cvVar2 = by4Var.c.d;
                cvVar2.getClass();
                int U2 = RecyclerView.U(dy4Var);
                if (U2 != -1) {
                    rh9 rh9Var = cvVar2.W0;
                    if (rh9Var == null) {
                        sh9 sh9Var = cvVar2.X0;
                        if (sh9Var != null) {
                            sh9Var.f(0.0f, 0.0f, U2, dy4Var);
                            break;
                        }
                    } else {
                        rh9Var.e(U2, dy4Var);
                        break;
                    }
                }
                break;
        }
    }
}
