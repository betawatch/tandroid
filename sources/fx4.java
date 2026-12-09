// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx4 b;
    public final /* synthetic */ ix4 c;

    public /* synthetic */ fx4(gx4 gx4Var, ix4 ix4Var, byte b) {
        this.a = b;
        this.b = gx4Var;
        this.c = ix4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ix4 ix4Var = this.c;
        gx4 gx4Var = this.b;
        switch (b) {
            case 0:
                cv cvVar = gx4Var.c.d;
                cvVar.getClass();
                int S = RecyclerView.S(ix4Var);
                if (S != -1) {
                    ve9 ve9Var = cvVar.U0;
                    if (ve9Var == null) {
                        we9 we9Var = cvVar.V0;
                        if (we9Var != null) {
                            we9Var.c(0.0f, 0.0f, S, ix4Var);
                            break;
                        }
                    } else {
                        ve9Var.d(S, ix4Var);
                        break;
                    }
                }
                break;
            default:
                cv cvVar2 = gx4Var.c.d;
                cvVar2.getClass();
                int S2 = RecyclerView.S(ix4Var);
                if (S2 != -1) {
                    xe9 xe9Var = cvVar2.W0;
                    if (xe9Var == null) {
                        ye9 ye9Var = cvVar2.X0;
                        if (ye9Var != null) {
                            ye9Var.c(0.0f, 0.0f, S2, ix4Var);
                            break;
                        }
                    } else {
                        xe9Var.d(S2, ix4Var);
                        break;
                    }
                }
                break;
        }
    }
}
