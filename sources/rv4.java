// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sv4 b;
    public final /* synthetic */ uv4 c;

    public /* synthetic */ rv4(sv4 sv4Var, uv4 uv4Var, byte b) {
        this.a = b;
        this.b = sv4Var;
        this.c = uv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv4 uv4Var = this.c;
        sv4 sv4Var = this.b;
        switch (b) {
            case 0:
                eu euVar = sv4Var.c.d;
                euVar.getClass();
                int S = RecyclerView.S(uv4Var);
                if (S != -1) {
                    ib9 ib9Var = euVar.U0;
                    if (ib9Var == null) {
                        jb9 jb9Var = euVar.V0;
                        if (jb9Var != null) {
                            jb9Var.h(0.0f, 0.0f, S, uv4Var);
                            break;
                        }
                    } else {
                        ib9Var.c(S, uv4Var);
                        break;
                    }
                }
                break;
            default:
                eu euVar2 = sv4Var.c.d;
                euVar2.getClass();
                int S2 = RecyclerView.S(uv4Var);
                if (S2 != -1) {
                    kb9 kb9Var = euVar2.W0;
                    if (kb9Var == null) {
                        lb9 lb9Var = euVar2.X0;
                        if (lb9Var != null) {
                            lb9Var.h(0.0f, 0.0f, S2, uv4Var);
                            break;
                        }
                    } else {
                        kb9Var.c(S2, uv4Var);
                        break;
                    }
                }
                break;
        }
    }
}
