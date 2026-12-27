// default package

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class t6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y6a b;

    public /* synthetic */ t6a(y6a y6aVar, byte b) {
        this.a = b;
        this.b = y6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y6a y6aVar = this.b;
        switch (b) {
            case 0:
                m8a m8aVar = y6aVar.Y;
                if (m8aVar != null && y6aVar.a0) {
                    y6aVar.a0 = false;
                    p21 p21Var = m8aVar.e;
                    Objects.requireNonNull(p21Var);
                    m8aVar.b.post(new y11(p21Var, (byte) 7));
                    break;
                } else if (!y6aVar.w && y6aVar.S != null && m8aVar == null) {
                    y6aVar.Y = new m8a(y6aVar.e, y6aVar.f, y6aVar.k(), new x6a(y6aVar));
                    n8a n8aVar = new n8a();
                    y6aVar.Z = n8aVar;
                    v6a v6aVar = y6aVar.T;
                    if (v6aVar != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = n8aVar.a;
                        if (!copyOnWriteArrayList.contains(v6aVar)) {
                            copyOnWriteArrayList.add(v6aVar);
                        }
                    }
                    y6aVar.Y.l(y6aVar.Z, null);
                    m8a m8aVar2 = y6aVar.Y;
                    float f = y6aVar.K;
                    m8aVar2.getClass();
                    m8aVar2.b.post(new gv(m8aVar2, f, (byte) 6));
                    y6aVar.Y.k(a.o());
                    m8a m8aVar3 = y6aVar.Y;
                    m8aVar3.getClass();
                    m8aVar3.b.post(new c7a(m8aVar3, (byte) 3));
                    break;
                }
                break;
            case 1:
                y6aVar.C(true);
                break;
            default:
                y6aVar.C(true);
                break;
        }
    }
}
