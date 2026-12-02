// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class pv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv9 b;

    public /* synthetic */ pv9(uv9 uv9Var, byte b) {
        this.a = b;
        this.b = uv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv9 uv9Var = this.b;
        switch (b) {
            case 0:
                uv9Var.Q = null;
                uv9Var.J();
                break;
            default:
                boolean z = uv9Var.w;
                if (!z) {
                    bx9 bx9Var = uv9Var.O;
                    if (bx9Var == null) {
                        uv9Var.P = false;
                        if (!z && bx9Var == null) {
                            byte b2 = 3;
                            if (!uv9Var.G) {
                                uv9Var.G = true;
                                ol.d3(new vd6(uv9Var, b2));
                            }
                            bx9 bx9Var2 = new bx9(uv9Var.e, uv9Var.f, uv9Var.k(), new sv9(uv9Var));
                            uv9Var.O = bx9Var2;
                            ax9 ax9Var = uv9Var.U;
                            tv9 tv9Var = ax9Var != null ? new tv9(uv9Var, ax9Var) : null;
                            uv9Var.V = tv9Var;
                            bx9Var2.l(tv9Var, null);
                            bx9 bx9Var3 = uv9Var.O;
                            float f = uv9Var.H;
                            bx9Var3.getClass();
                            bx9Var3.b.post(new ut(bx9Var3, f, (byte) 5));
                            uv9Var.O.k(a.o());
                            bx9 bx9Var4 = uv9Var.O;
                            bx9Var4.getClass();
                            bx9Var4.b.post(new rv9(bx9Var4, b2));
                            break;
                        }
                    } else if (uv9Var.P) {
                        uv9Var.P = false;
                        v01 v01Var = bx9Var.e;
                        Objects.requireNonNull(v01Var);
                        bx9Var.b.post(new e01(v01Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
