// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class i0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0a b;

    public /* synthetic */ i0a(m0a m0aVar, byte b) {
        this.a = b;
        this.b = m0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m0a m0aVar = this.b;
        switch (b) {
            case 0:
                m0aVar.T = null;
                m0aVar.J();
                break;
            default:
                boolean z = m0aVar.w;
                if (!z) {
                    p1a p1aVar = m0aVar.R;
                    if (p1aVar == null) {
                        m0aVar.S = false;
                        if (!z && p1aVar == null) {
                            byte b2 = 3;
                            if (!m0aVar.J) {
                                m0aVar.J = true;
                                nm.h3(new ug6(m0aVar, (byte) 3));
                            }
                            p1a p1aVar2 = new p1a(m0aVar.e, m0aVar.f, m0aVar.k(), new h39(m0aVar, (byte) 10));
                            m0aVar.R = p1aVar2;
                            o1a o1aVar = m0aVar.X;
                            l0a l0aVar = o1aVar != null ? new l0a(m0aVar, o1aVar) : null;
                            m0aVar.Y = l0aVar;
                            p1aVar2.l(l0aVar, null);
                            p1a p1aVar3 = m0aVar.R;
                            float f = m0aVar.K;
                            p1aVar3.getClass();
                            p1aVar3.b.post(new su(p1aVar3, f, (byte) 6));
                            m0aVar.R.k(a.o());
                            p1a p1aVar4 = m0aVar.R;
                            p1aVar4.getClass();
                            p1aVar4.b.post(new k0a(p1aVar4, b2));
                            break;
                        }
                    } else if (m0aVar.S) {
                        m0aVar.S = false;
                        p11 p11Var = p1aVar.e;
                        Objects.requireNonNull(p11Var);
                        p1aVar.b.post(new y01(p11Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
