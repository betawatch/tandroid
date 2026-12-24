// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c35 b;
    public final /* synthetic */ e35 c;

    public /* synthetic */ b35(c35 c35Var, e35 e35Var, byte b) {
        this.a = b;
        this.b = c35Var;
        this.c = e35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e35 e35Var = this.c;
        c35 c35Var = this.b;
        switch (b) {
            case 0:
                ew ewVar = c35Var.c.d;
                ewVar.getClass();
                int U = RecyclerView.U(e35Var);
                if (U != -1) {
                    io9 io9Var = ewVar.X0;
                    if (io9Var == null) {
                        jo9 jo9Var = ewVar.Y0;
                        if (jo9Var != null) {
                            jo9Var.f(0.0f, 0.0f, U, e35Var);
                            break;
                        }
                    } else {
                        io9Var.d(U, e35Var);
                        break;
                    }
                }
                break;
            default:
                ew ewVar2 = c35Var.c.d;
                ewVar2.getClass();
                int U2 = RecyclerView.U(e35Var);
                if (U2 != -1) {
                    ko9 ko9Var = ewVar2.Z0;
                    if (ko9Var == null) {
                        lo9 lo9Var = ewVar2.a1;
                        if (lo9Var != null) {
                            lo9Var.f(0.0f, 0.0f, U2, e35Var);
                            break;
                        }
                    } else {
                        ko9Var.d(U2, e35Var);
                        break;
                    }
                }
                break;
        }
    }
}
