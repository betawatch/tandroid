// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ey9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy9 b;

    public /* synthetic */ ey9(jy9 jy9Var, byte b) {
        this.a = b;
        this.b = jy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jy9 jy9Var = this.b;
        switch (b) {
            case 0:
                jy9Var.Q = null;
                jy9Var.J();
                break;
            default:
                boolean z = jy9Var.w;
                if (!z) {
                    pz9 pz9Var = jy9Var.O;
                    if (pz9Var == null) {
                        jy9Var.P = false;
                        if (!z && pz9Var == null) {
                            byte b2 = 3;
                            if (!jy9Var.G) {
                                jy9Var.G = true;
                                bm.f3(new qf6(jy9Var, b2));
                            }
                            pz9 pz9Var2 = new pz9(jy9Var.e, jy9Var.f, jy9Var.k(), new hy9(jy9Var));
                            jy9Var.O = pz9Var2;
                            oz9 oz9Var = jy9Var.U;
                            iy9 iy9Var = oz9Var != null ? new iy9(jy9Var, oz9Var) : null;
                            jy9Var.V = iy9Var;
                            pz9Var2.l(iy9Var, null);
                            pz9 pz9Var3 = jy9Var.O;
                            float f = jy9Var.H;
                            pz9Var3.getClass();
                            pz9Var3.b.post(new fu(pz9Var3, f, (byte) 5));
                            jy9Var.O.k(a.o());
                            pz9 pz9Var4 = jy9Var.O;
                            pz9Var4.getClass();
                            pz9Var4.b.post(new gy9(pz9Var4, b2));
                            break;
                        }
                    } else if (jy9Var.P) {
                        jy9Var.P = false;
                        g11 g11Var = pz9Var.e;
                        Objects.requireNonNull(g11Var);
                        pz9Var.b.post(new p01(g11Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
