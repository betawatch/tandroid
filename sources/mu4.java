// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu4 b;
    public final /* synthetic */ pu4 c;

    public /* synthetic */ mu4(nu4 nu4Var, pu4 pu4Var, byte b) {
        this.a = b;
        this.b = nu4Var;
        this.c = pu4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pu4 pu4Var = this.c;
        nu4 nu4Var = this.b;
        switch (b) {
            case 0:
                fu fuVar = nu4Var.c.d;
                fuVar.getClass();
                int S = RecyclerView.S(pu4Var);
                if (S != -1) {
                    z89 z89Var = fuVar.U0;
                    if (z89Var == null) {
                        a99 a99Var = fuVar.V0;
                        if (a99Var != null) {
                            a99Var.d(0.0f, 0.0f, S, pu4Var);
                            break;
                        }
                    } else {
                        z89Var.e(S, pu4Var);
                        break;
                    }
                }
                break;
            default:
                fu fuVar2 = nu4Var.c.d;
                fuVar2.getClass();
                int S2 = RecyclerView.S(pu4Var);
                if (S2 != -1) {
                    b99 b99Var = fuVar2.W0;
                    if (b99Var == null) {
                        c99 c99Var = fuVar2.X0;
                        if (c99Var != null) {
                            c99Var.d(0.0f, 0.0f, S2, pu4Var);
                            break;
                        }
                    } else {
                        b99Var.e(S2, pu4Var);
                        break;
                    }
                }
                break;
        }
    }
}
