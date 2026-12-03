// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw4 b;
    public final /* synthetic */ pw4 c;

    public /* synthetic */ mw4(nw4 nw4Var, pw4 pw4Var, byte b) {
        this.a = b;
        this.b = nw4Var;
        this.c = pw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pw4 pw4Var = this.c;
        nw4 nw4Var = this.b;
        switch (b) {
            case 0:
                su suVar = nw4Var.c.d;
                suVar.getClass();
                int S = RecyclerView.S(pw4Var);
                if (S != -1) {
                    ac9 ac9Var = suVar.U0;
                    if (ac9Var == null) {
                        bc9 bc9Var = suVar.V0;
                        if (bc9Var != null) {
                            bc9Var.h(0.0f, 0.0f, S, pw4Var);
                            break;
                        }
                    } else {
                        ac9Var.c(S, pw4Var);
                        break;
                    }
                }
                break;
            default:
                su suVar2 = nw4Var.c.d;
                suVar2.getClass();
                int S2 = RecyclerView.S(pw4Var);
                if (S2 != -1) {
                    cc9 cc9Var = suVar2.W0;
                    if (cc9Var == null) {
                        dc9 dc9Var = suVar2.X0;
                        if (dc9Var != null) {
                            dc9Var.h(0.0f, 0.0f, S2, pw4Var);
                            break;
                        }
                    } else {
                        cc9Var.c(S2, pw4Var);
                        break;
                    }
                }
                break;
        }
    }
}
