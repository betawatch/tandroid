// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw4 b;
    public final /* synthetic */ jw4 c;

    public /* synthetic */ gw4(hw4 hw4Var, jw4 jw4Var, byte b) {
        this.a = b;
        this.b = hw4Var;
        this.c = jw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jw4 jw4Var = this.c;
        hw4 hw4Var = this.b;
        switch (b) {
            case 0:
                pv pvVar = hw4Var.c.d;
                pvVar.getClass();
                int U = RecyclerView.U(jw4Var);
                if (U != -1) {
                    fb9 fb9Var = pvVar.X0;
                    if (fb9Var == null) {
                        gb9 gb9Var = pvVar.Y0;
                        if (gb9Var != null) {
                            gb9Var.e(0.0f, 0.0f, U, jw4Var);
                            break;
                        }
                    } else {
                        fb9Var.f(U, jw4Var);
                        break;
                    }
                }
                break;
            default:
                pv pvVar2 = hw4Var.c.d;
                pvVar2.getClass();
                int U2 = RecyclerView.U(jw4Var);
                if (U2 != -1) {
                    hb9 hb9Var = pvVar2.Z0;
                    if (hb9Var == null) {
                        ib9 ib9Var = pvVar2.a1;
                        if (ib9Var != null) {
                            ib9Var.e(0.0f, 0.0f, U2, jw4Var);
                            break;
                        }
                    } else {
                        hb9Var.f(U2, jw4Var);
                        break;
                    }
                }
                break;
        }
    }
}
