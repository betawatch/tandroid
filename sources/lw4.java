// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw4 b;
    public final /* synthetic */ ow4 c;

    public /* synthetic */ lw4(mw4 mw4Var, ow4 ow4Var, byte b) {
        this.a = b;
        this.b = mw4Var;
        this.c = ow4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ow4 ow4Var = this.c;
        mw4 mw4Var = this.b;
        switch (b) {
            case 0:
                ru ruVar = mw4Var.c.d;
                ruVar.getClass();
                int S = RecyclerView.S(ow4Var);
                if (S != -1) {
                    ac9 ac9Var = ruVar.U0;
                    if (ac9Var == null) {
                        bc9 bc9Var = ruVar.V0;
                        if (bc9Var != null) {
                            bc9Var.h(0.0f, 0.0f, S, ow4Var);
                            break;
                        }
                    } else {
                        ac9Var.c(S, ow4Var);
                        break;
                    }
                }
                break;
            default:
                ru ruVar2 = mw4Var.c.d;
                ruVar2.getClass();
                int S2 = RecyclerView.S(ow4Var);
                if (S2 != -1) {
                    cc9 cc9Var = ruVar2.W0;
                    if (cc9Var == null) {
                        dc9 dc9Var = ruVar2.X0;
                        if (dc9Var != null) {
                            dc9Var.h(0.0f, 0.0f, S2, ow4Var);
                            break;
                        }
                    } else {
                        cc9Var.c(S2, ow4Var);
                        break;
                    }
                }
                break;
        }
    }
}
