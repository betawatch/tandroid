// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ov9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv9 b;

    public /* synthetic */ ov9(tv9 tv9Var, byte b) {
        this.a = b;
        this.b = tv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tv9 tv9Var = this.b;
        switch (b) {
            case 0:
                tv9Var.Q = null;
                tv9Var.J();
                break;
            default:
                boolean z = tv9Var.w;
                if (!z) {
                    ax9 ax9Var = tv9Var.O;
                    if (ax9Var == null) {
                        tv9Var.P = false;
                        if (!z && ax9Var == null) {
                            byte b2 = 3;
                            if (!tv9Var.G) {
                                tv9Var.G = true;
                                ol.d3(new ud6(tv9Var, b2));
                            }
                            ax9 ax9Var2 = new ax9(tv9Var.e, tv9Var.f, tv9Var.k(), new rv9(tv9Var));
                            tv9Var.O = ax9Var2;
                            zw9 zw9Var = tv9Var.U;
                            sv9 sv9Var = zw9Var != null ? new sv9(tv9Var, zw9Var) : null;
                            tv9Var.V = sv9Var;
                            ax9Var2.l(sv9Var, null);
                            ax9 ax9Var3 = tv9Var.O;
                            float f = tv9Var.H;
                            ax9Var3.getClass();
                            ax9Var3.b.post(new ut(ax9Var3, f, (byte) 5));
                            tv9Var.O.k(a.o());
                            ax9 ax9Var4 = tv9Var.O;
                            ax9Var4.getClass();
                            ax9Var4.b.post(new qv9(ax9Var4, b2));
                            break;
                        }
                    } else if (tv9Var.P) {
                        tv9Var.P = false;
                        v01 v01Var = ax9Var.e;
                        Objects.requireNonNull(v01Var);
                        ax9Var.b.post(new e01(v01Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
