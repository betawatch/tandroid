// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz9 b;

    public /* synthetic */ dz9(iz9 iz9Var, byte b) {
        this.a = b;
        this.b = iz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iz9 iz9Var = this.b;
        switch (b) {
            case 0:
                iz9Var.Q = null;
                iz9Var.J();
                break;
            default:
                boolean z = iz9Var.w;
                if (!z) {
                    o0a o0aVar = iz9Var.O;
                    if (o0aVar == null) {
                        iz9Var.P = false;
                        if (!z && o0aVar == null) {
                            byte b2 = 3;
                            if (!iz9Var.G) {
                                iz9Var.G = true;
                                bm.f3(new ng6(iz9Var, b2));
                            }
                            o0a o0aVar2 = new o0a(iz9Var.e, iz9Var.f, iz9Var.k(), new gz9(iz9Var));
                            iz9Var.O = o0aVar2;
                            n0a n0aVar = iz9Var.U;
                            hz9 hz9Var = n0aVar != null ? new hz9(iz9Var, n0aVar) : null;
                            iz9Var.V = hz9Var;
                            o0aVar2.l(hz9Var, null);
                            o0a o0aVar3 = iz9Var.O;
                            float f = iz9Var.H;
                            o0aVar3.getClass();
                            o0aVar3.b.post(new gu(o0aVar3, f, (byte) 5));
                            iz9Var.O.k(a.o());
                            o0a o0aVar4 = iz9Var.O;
                            o0aVar4.getClass();
                            o0aVar4.b.post(new fz9(o0aVar4, b2));
                            break;
                        }
                    } else if (iz9Var.P) {
                        iz9Var.P = false;
                        g11 g11Var = o0aVar.e;
                        Objects.requireNonNull(g11Var);
                        o0aVar.b.post(new p01(g11Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
