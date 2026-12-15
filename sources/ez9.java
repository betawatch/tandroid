// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ez9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz9 b;

    public /* synthetic */ ez9(jz9 jz9Var, byte b) {
        this.a = b;
        this.b = jz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jz9 jz9Var = this.b;
        switch (b) {
            case 0:
                jz9Var.Q = null;
                jz9Var.J();
                break;
            default:
                boolean z = jz9Var.w;
                if (!z) {
                    p0a p0aVar = jz9Var.O;
                    if (p0aVar == null) {
                        jz9Var.P = false;
                        if (!z && p0aVar == null) {
                            byte b2 = 3;
                            if (!jz9Var.G) {
                                jz9Var.G = true;
                                bm.f3(new og6(jz9Var, b2));
                            }
                            p0a p0aVar2 = new p0a(jz9Var.e, jz9Var.f, jz9Var.k(), new hz9(jz9Var));
                            jz9Var.O = p0aVar2;
                            o0a o0aVar = jz9Var.U;
                            iz9 iz9Var = o0aVar != null ? new iz9(jz9Var, o0aVar) : null;
                            jz9Var.V = iz9Var;
                            p0aVar2.l(iz9Var, null);
                            p0a p0aVar3 = jz9Var.O;
                            float f = jz9Var.H;
                            p0aVar3.getClass();
                            p0aVar3.b.post(new gu(p0aVar3, f, (byte) 5));
                            jz9Var.O.k(a.o());
                            p0a p0aVar4 = jz9Var.O;
                            p0aVar4.getClass();
                            p0aVar4.b.post(new gz9(p0aVar4, b2));
                            break;
                        }
                    } else if (jz9Var.P) {
                        jz9Var.P = false;
                        g11 g11Var = p0aVar.e;
                        Objects.requireNonNull(g11Var);
                        p0aVar.b.post(new p01(g11Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
