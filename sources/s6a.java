// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x6a b;

    public /* synthetic */ s6a(x6a x6aVar, byte b) {
        this.a = b;
        this.b = x6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x6a x6aVar = this.b;
        switch (b) {
            case 0:
                x6aVar.T = null;
                x6aVar.J();
                break;
            default:
                boolean z = x6aVar.w;
                if (!z) {
                    d8a d8aVar = x6aVar.R;
                    if (d8aVar == null) {
                        x6aVar.S = false;
                        if (!z && d8aVar == null) {
                            byte b2 = 3;
                            if (!x6aVar.J) {
                                x6aVar.J = true;
                                cm.f3(new ul6(x6aVar, b2));
                            }
                            d8a d8aVar2 = new d8a(x6aVar.e, x6aVar.f, x6aVar.k(), new v6a(x6aVar));
                            x6aVar.R = d8aVar2;
                            c8a c8aVar = x6aVar.X;
                            w6a w6aVar = c8aVar != null ? new w6a(x6aVar, c8aVar) : null;
                            x6aVar.Y = w6aVar;
                            d8aVar2.l(w6aVar, null);
                            d8a d8aVar3 = x6aVar.R;
                            float f = x6aVar.K;
                            d8aVar3.getClass();
                            d8aVar3.b.post(new iu(d8aVar3, f, (byte) 6));
                            x6aVar.R.k(a.o());
                            d8a d8aVar4 = x6aVar.R;
                            d8aVar4.getClass();
                            d8aVar4.b.post(new u6a(d8aVar4, b2));
                            break;
                        }
                    } else if (x6aVar.S) {
                        x6aVar.S = false;
                        w11 w11Var = d8aVar.e;
                        Objects.requireNonNull(w11Var);
                        d8aVar.b.post(new f11(w11Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
