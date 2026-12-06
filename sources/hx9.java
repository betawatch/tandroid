// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class hx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx9 b;

    public /* synthetic */ hx9(nx9 nx9Var, byte b) {
        this.a = b;
        this.b = nx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nx9 nx9Var = this.b;
        switch (b) {
            case 0:
                nx9Var.Q = null;
                nx9Var.J();
                break;
            default:
                boolean z = nx9Var.w;
                if (!z) {
                    uy9 uy9Var = nx9Var.O;
                    if (uy9Var == null) {
                        nx9Var.P = false;
                        if (!z && uy9Var == null) {
                            byte b2 = 3;
                            if (!nx9Var.G) {
                                nx9Var.G = true;
                                ul.e3(new le6(nx9Var, b2));
                            }
                            uy9 uy9Var2 = new uy9(nx9Var.e, nx9Var.f, nx9Var.k(), new kx9(nx9Var));
                            nx9Var.O = uy9Var2;
                            ty9 ty9Var = nx9Var.U;
                            mx9 mx9Var = ty9Var != null ? new mx9(nx9Var, ty9Var) : null;
                            nx9Var.V = mx9Var;
                            uy9Var2.l(mx9Var, null);
                            uy9 uy9Var3 = nx9Var.O;
                            float f = nx9Var.H;
                            uy9Var3.getClass();
                            uy9Var3.b.post(new au(uy9Var3, f, (byte) 5));
                            nx9Var.O.k(a.o());
                            uy9 uy9Var4 = nx9Var.O;
                            uy9Var4.getClass();
                            uy9Var4.b.post(new jx9(uy9Var4, b2));
                            break;
                        }
                    } else if (nx9Var.P) {
                        nx9Var.P = false;
                        b11 b11Var = uy9Var.e;
                        Objects.requireNonNull(b11Var);
                        uy9Var.b.post(new k01(b11Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
