// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx4 b;
    public final /* synthetic */ dx4 c;

    public /* synthetic */ ax4(bx4 bx4Var, dx4 dx4Var, byte b) {
        this.a = b;
        this.b = bx4Var;
        this.c = dx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dx4 dx4Var = this.c;
        bx4 bx4Var = this.b;
        switch (b) {
            case 0:
                xu xuVar = bx4Var.c.d;
                xuVar.getClass();
                int S = RecyclerView.S(dx4Var);
                if (S != -1) {
                    qd9 qd9Var = xuVar.U0;
                    if (qd9Var == null) {
                        rd9 rd9Var = xuVar.V0;
                        if (rd9Var != null) {
                            rd9Var.c(0.0f, 0.0f, S, dx4Var);
                            break;
                        }
                    } else {
                        qd9Var.d(S, dx4Var);
                        break;
                    }
                }
                break;
            default:
                xu xuVar2 = bx4Var.c.d;
                xuVar2.getClass();
                int S2 = RecyclerView.S(dx4Var);
                if (S2 != -1) {
                    sd9 sd9Var = xuVar2.W0;
                    if (sd9Var == null) {
                        td9 td9Var = xuVar2.X0;
                        if (td9Var != null) {
                            td9Var.c(0.0f, 0.0f, S2, dx4Var);
                            break;
                        }
                    } else {
                        sd9Var.d(S2, dx4Var);
                        break;
                    }
                }
                break;
        }
    }
}
