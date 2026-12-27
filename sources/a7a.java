// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f7a b;

    public /* synthetic */ a7a(f7a f7aVar, byte b) {
        this.a = b;
        this.b = f7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f7a f7aVar = this.b;
        switch (b) {
            case 0:
                f7aVar.T = null;
                f7aVar.J();
                break;
            default:
                boolean z = f7aVar.w;
                if (!z) {
                    m8a m8aVar = f7aVar.R;
                    if (m8aVar == null) {
                        f7aVar.S = false;
                        if (!z && m8aVar == null) {
                            byte b2 = 3;
                            if (!f7aVar.J) {
                                f7aVar.J = true;
                                an.h3(new um6(f7aVar, b2));
                            }
                            m8a m8aVar2 = new m8a(f7aVar.e, f7aVar.f, f7aVar.k(), new d7a(f7aVar));
                            f7aVar.R = m8aVar2;
                            l8a l8aVar = f7aVar.X;
                            e7a e7aVar = l8aVar != null ? new e7a(f7aVar, l8aVar) : null;
                            f7aVar.Y = e7aVar;
                            m8aVar2.l(e7aVar, null);
                            m8a m8aVar3 = f7aVar.R;
                            float f = f7aVar.K;
                            m8aVar3.getClass();
                            m8aVar3.b.post(new gv(m8aVar3, f, (byte) 6));
                            f7aVar.R.k(a.o());
                            m8a m8aVar4 = f7aVar.R;
                            m8aVar4.getClass();
                            m8aVar4.b.post(new c7a(m8aVar4, b2));
                            break;
                        }
                    } else if (f7aVar.S) {
                        f7aVar.S = false;
                        p21 p21Var = m8aVar.e;
                        Objects.requireNonNull(p21Var);
                        m8aVar.b.post(new y11(p21Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
