// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class az9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fz9 b;

    public /* synthetic */ az9(fz9 fz9Var, byte b) {
        this.a = b;
        this.b = fz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fz9 fz9Var = this.b;
        switch (b) {
            case 0:
                fz9Var.Q = null;
                fz9Var.J();
                break;
            default:
                boolean z = fz9Var.w;
                if (!z) {
                    l0a l0aVar = fz9Var.O;
                    if (l0aVar == null) {
                        fz9Var.P = false;
                        if (!z && l0aVar == null) {
                            byte b2 = 3;
                            if (!fz9Var.G) {
                                fz9Var.G = true;
                                bm.f3(new lg6(fz9Var, b2));
                            }
                            l0a l0aVar2 = new l0a(fz9Var.e, fz9Var.f, fz9Var.k(), new dz9(fz9Var));
                            fz9Var.O = l0aVar2;
                            k0a k0aVar = fz9Var.U;
                            ez9 ez9Var = k0aVar != null ? new ez9(fz9Var, k0aVar) : null;
                            fz9Var.V = ez9Var;
                            l0aVar2.l(ez9Var, null);
                            l0a l0aVar3 = fz9Var.O;
                            float f = fz9Var.H;
                            l0aVar3.getClass();
                            l0aVar3.b.post(new gu(l0aVar3, f, (byte) 5));
                            fz9Var.O.k(a.o());
                            l0a l0aVar4 = fz9Var.O;
                            l0aVar4.getClass();
                            l0aVar4.b.post(new cz9(l0aVar4, b2));
                            break;
                        }
                    } else if (fz9Var.P) {
                        fz9Var.P = false;
                        g11 g11Var = l0aVar.e;
                        Objects.requireNonNull(g11Var);
                        l0aVar.b.post(new p01(g11Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
