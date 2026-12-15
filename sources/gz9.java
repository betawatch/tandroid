// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz9 b;

    public /* synthetic */ gz9(lz9 lz9Var, byte b) {
        this.a = b;
        this.b = lz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lz9 lz9Var = this.b;
        switch (b) {
            case 0:
                lz9Var.Q = null;
                lz9Var.J();
                break;
            default:
                boolean z = lz9Var.w;
                if (!z) {
                    r0a r0aVar = lz9Var.O;
                    if (r0aVar == null) {
                        lz9Var.P = false;
                        if (!z && r0aVar == null) {
                            byte b2 = 3;
                            if (!lz9Var.G) {
                                lz9Var.G = true;
                                bm.f3(new qg6(lz9Var, b2));
                            }
                            r0a r0aVar2 = new r0a(lz9Var.e, lz9Var.f, lz9Var.k(), new jz9(lz9Var));
                            lz9Var.O = r0aVar2;
                            q0a q0aVar = lz9Var.U;
                            kz9 kz9Var = q0aVar != null ? new kz9(lz9Var, q0aVar) : null;
                            lz9Var.V = kz9Var;
                            r0aVar2.l(kz9Var, null);
                            r0a r0aVar3 = lz9Var.O;
                            float f = lz9Var.H;
                            r0aVar3.getClass();
                            r0aVar3.b.post(new gu(r0aVar3, f, (byte) 5));
                            lz9Var.O.k(a.o());
                            r0a r0aVar4 = lz9Var.O;
                            r0aVar4.getClass();
                            r0aVar4.b.post(new iz9(r0aVar4, b2));
                            break;
                        }
                    } else if (lz9Var.P) {
                        lz9Var.P = false;
                        g11 g11Var = r0aVar.e;
                        Objects.requireNonNull(g11Var);
                        r0aVar.b.post(new p01(g11Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
