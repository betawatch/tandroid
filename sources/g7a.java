// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class g7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l7a b;

    public /* synthetic */ g7a(l7a l7aVar, byte b) {
        this.a = b;
        this.b = l7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l7a l7aVar = this.b;
        switch (b) {
            case 0:
                l7aVar.T = null;
                l7aVar.J();
                break;
            default:
                boolean z = l7aVar.w;
                if (!z) {
                    s8a s8aVar = l7aVar.R;
                    if (s8aVar == null) {
                        l7aVar.S = false;
                        if (!z && s8aVar == null) {
                            byte b2 = 3;
                            if (!l7aVar.J) {
                                l7aVar.J = true;
                                cn.g3(new an6(l7aVar, b2));
                            }
                            s8a s8aVar2 = new s8a(l7aVar.e, l7aVar.f, l7aVar.k(), new j7a(l7aVar));
                            l7aVar.R = s8aVar2;
                            r8a r8aVar = l7aVar.X;
                            k7a k7aVar = r8aVar != null ? new k7a(l7aVar, r8aVar) : null;
                            l7aVar.Y = k7aVar;
                            s8aVar2.l(k7aVar, null);
                            s8a s8aVar3 = l7aVar.R;
                            float f = l7aVar.K;
                            s8aVar3.getClass();
                            s8aVar3.b.post(new iv(s8aVar3, f, (byte) 6));
                            l7aVar.R.k(a.o());
                            s8a s8aVar4 = l7aVar.R;
                            s8aVar4.getClass();
                            s8aVar4.b.post(new i7a(s8aVar4, b2));
                            break;
                        }
                    } else if (l7aVar.S) {
                        l7aVar.S = false;
                        u21 u21Var = s8aVar.e;
                        Objects.requireNonNull(u21Var);
                        s8aVar.b.post(new d21(u21Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
