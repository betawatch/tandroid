// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv4 b;
    public final /* synthetic */ vv4 c;

    public /* synthetic */ sv4(tv4 tv4Var, vv4 vv4Var, byte b) {
        this.a = b;
        this.b = tv4Var;
        this.c = vv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vv4 vv4Var = this.c;
        tv4 tv4Var = this.b;
        switch (b) {
            case 0:
                eu euVar = tv4Var.c.d;
                euVar.getClass();
                int S = RecyclerView.S(vv4Var);
                if (S != -1) {
                    hb9 hb9Var = euVar.U0;
                    if (hb9Var == null) {
                        ib9 ib9Var = euVar.V0;
                        if (ib9Var != null) {
                            ib9Var.h(0.0f, 0.0f, S, vv4Var);
                            break;
                        }
                    } else {
                        hb9Var.c(S, vv4Var);
                        break;
                    }
                }
                break;
            default:
                eu euVar2 = tv4Var.c.d;
                euVar2.getClass();
                int S2 = RecyclerView.S(vv4Var);
                if (S2 != -1) {
                    jb9 jb9Var = euVar2.W0;
                    if (jb9Var == null) {
                        kb9 kb9Var = euVar2.X0;
                        if (kb9Var != null) {
                            kb9Var.h(0.0f, 0.0f, S2, vv4Var);
                            break;
                        }
                    } else {
                        jb9Var.c(S2, vv4Var);
                        break;
                    }
                }
                break;
        }
    }
}
