// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                pv pvVar = nu4Var.c.d;
                pvVar.getClass();
                int U = RecyclerView.U(pu4Var);
                if (U != -1) {
                    o79 o79Var = pvVar.X0;
                    if (o79Var == null) {
                        p79 p79Var = pvVar.Y0;
                        if (p79Var != null) {
                            p79Var.g(0.0f, 0.0f, U, pu4Var);
                            break;
                        }
                    } else {
                        o79Var.f(U, pu4Var);
                        break;
                    }
                }
                break;
            default:
                pv pvVar2 = nu4Var.c.d;
                pvVar2.getClass();
                int U2 = RecyclerView.U(pu4Var);
                if (U2 != -1) {
                    q79 q79Var = pvVar2.Z0;
                    if (q79Var == null) {
                        r79 r79Var = pvVar2.a1;
                        if (r79Var != null) {
                            r79Var.g(0.0f, 0.0f, U2, pu4Var);
                            break;
                        }
                    } else {
                        q79Var.f(U2, pu4Var);
                        break;
                    }
                }
                break;
        }
    }
}
