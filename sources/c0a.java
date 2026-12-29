// default package

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class c0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g0a b;

    public /* synthetic */ c0a(g0a g0aVar, byte b) {
        this.a = b;
        this.b = g0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g0a g0aVar = this.b;
        switch (b) {
            case 0:
                p1a p1aVar = g0aVar.Y;
                if (p1aVar != null && g0aVar.a0) {
                    g0aVar.a0 = false;
                    p11 p11Var = p1aVar.e;
                    Objects.requireNonNull(p11Var);
                    p1aVar.b.post(new y01(p11Var, (byte) 7));
                    break;
                } else if (!g0aVar.w && g0aVar.S != null && p1aVar == null) {
                    g0aVar.Y = new p1a(g0aVar.e, g0aVar.f, g0aVar.k(), new xa8(g0aVar, (byte) 18));
                    q1a q1aVar = new q1a();
                    g0aVar.Z = q1aVar;
                    e0a e0aVar = g0aVar.T;
                    if (e0aVar != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = q1aVar.a;
                        if (!copyOnWriteArrayList.contains(e0aVar)) {
                            copyOnWriteArrayList.add(e0aVar);
                        }
                    }
                    g0aVar.Y.l(g0aVar.Z, null);
                    p1a p1aVar2 = g0aVar.Y;
                    float f = g0aVar.K;
                    p1aVar2.getClass();
                    p1aVar2.b.post(new su(p1aVar2, f, (byte) 6));
                    g0aVar.Y.k(a.o());
                    p1a p1aVar3 = g0aVar.Y;
                    p1aVar3.getClass();
                    p1aVar3.b.post(new k0a(p1aVar3, (byte) 3));
                    break;
                }
                break;
            case 1:
                g0aVar.C(true);
                break;
            default:
                g0aVar.C(true);
                break;
        }
    }
}
