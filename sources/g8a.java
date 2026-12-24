// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l8a b;

    public /* synthetic */ g8a(l8a l8aVar, byte b) {
        this.a = b;
        this.b = l8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l8a l8aVar = this.b;
        switch (b) {
            case 0:
                l8aVar.T = null;
                l8aVar.J();
                break;
            default:
                boolean z = l8aVar.w;
                if (!z) {
                    s9a s9aVar = l8aVar.R;
                    if (s9aVar == null) {
                        l8aVar.S = false;
                        if (!z && s9aVar == null) {
                            byte b2 = 3;
                            if (!l8aVar.J) {
                                l8aVar.J = true;
                                cn.g3(new dn6(l8aVar, b2));
                            }
                            s9a s9aVar2 = new s9a(l8aVar.e, l8aVar.f, l8aVar.k(), new j8a(l8aVar));
                            l8aVar.R = s9aVar2;
                            r9a r9aVar = l8aVar.X;
                            k8a k8aVar = r9aVar != null ? new k8a(l8aVar, r9aVar) : null;
                            l8aVar.Y = k8aVar;
                            s9aVar2.l(k8aVar, null);
                            s9a s9aVar3 = l8aVar.R;
                            float f = l8aVar.K;
                            s9aVar3.getClass();
                            s9aVar3.b.post(new iv(s9aVar3, f, (byte) 6));
                            l8aVar.R.k(a.o());
                            s9a s9aVar4 = l8aVar.R;
                            s9aVar4.getClass();
                            s9aVar4.b.post(new i8a(s9aVar4, b2));
                            break;
                        }
                    } else if (l8aVar.S) {
                        l8aVar.S = false;
                        w21 w21Var = s9aVar.e;
                        Objects.requireNonNull(w21Var);
                        s9aVar.b.post(new f21(w21Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
