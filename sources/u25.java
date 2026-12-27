// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v25 b;
    public final /* synthetic */ x25 c;

    public /* synthetic */ u25(v25 v25Var, x25 x25Var, byte b) {
        this.a = b;
        this.b = v25Var;
        this.c = x25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x25 x25Var = this.c;
        v25 v25Var = this.b;
        switch (b) {
            case 0:
                cw cwVar = v25Var.c.d;
                cwVar.getClass();
                int U = RecyclerView.U(x25Var);
                if (U != -1) {
                    dn9 dn9Var = cwVar.X0;
                    if (dn9Var == null) {
                        en9 en9Var = cwVar.Y0;
                        if (en9Var != null) {
                            en9Var.d(0.0f, 0.0f, U, x25Var);
                            break;
                        }
                    } else {
                        dn9Var.e(U, x25Var);
                        break;
                    }
                }
                break;
            default:
                cw cwVar2 = v25Var.c.d;
                cwVar2.getClass();
                int U2 = RecyclerView.U(x25Var);
                if (U2 != -1) {
                    fn9 fn9Var = cwVar2.Z0;
                    if (fn9Var == null) {
                        gn9 gn9Var = cwVar2.a1;
                        if (gn9Var != null) {
                            gn9Var.d(0.0f, 0.0f, U2, x25Var);
                            break;
                        }
                    } else {
                        fn9Var.e(U2, x25Var);
                        break;
                    }
                }
                break;
        }
    }
}
