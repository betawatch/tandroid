// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx4 b;
    public final /* synthetic */ xx4 c;

    public /* synthetic */ tx4(vx4 vx4Var, xx4 xx4Var, byte b) {
        this.a = b;
        this.b = vx4Var;
        this.c = xx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xx4 xx4Var = this.c;
        vx4 vx4Var = this.b;
        switch (b) {
            case 0:
                cv cvVar = vx4Var.c.d;
                cvVar.getClass();
                int T = RecyclerView.T(xx4Var);
                if (T != -1) {
                    sf9 sf9Var = cvVar.U0;
                    if (sf9Var == null) {
                        tf9 tf9Var = cvVar.V0;
                        if (tf9Var != null) {
                            tf9Var.g(0.0f, 0.0f, T, xx4Var);
                            break;
                        }
                    } else {
                        sf9Var.c(T, xx4Var);
                        break;
                    }
                }
                break;
            default:
                cv cvVar2 = vx4Var.c.d;
                cvVar2.getClass();
                int T2 = RecyclerView.T(xx4Var);
                if (T2 != -1) {
                    uf9 uf9Var = cvVar2.W0;
                    if (uf9Var == null) {
                        vf9 vf9Var = cvVar2.X0;
                        if (vf9Var != null) {
                            vf9Var.g(0.0f, 0.0f, T2, xx4Var);
                            break;
                        }
                    } else {
                        uf9Var.c(T2, xx4Var);
                        break;
                    }
                }
                break;
        }
    }
}
