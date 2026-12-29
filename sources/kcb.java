// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kcb extends v81 {
    @Override // v81
    public final void e(int i, Object obj, nbf nbfVar) {
        cn7.c0(i).a.b(new n19(i, obj, nbfVar, (byte) 19));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v81
    public final void f(int i, Object obj, long j, u81 u81Var) {
        x0e x0eVar;
        Integer num = (Integer) obj;
        byte b = 2;
        if (num.intValue() == 1) {
            b1e b1eVar = new b1e();
            b1eVar.hash = (int) j;
            x0eVar = b1eVar;
        } else if (num.intValue() == 2) {
            a1e a1eVar = new a1e();
            a1eVar.hash = (int) j;
            x0eVar = a1eVar;
        } else if (num.intValue() == 3) {
            c1e c1eVar = new c1e();
            c1eVar.hash = (int) j;
            x0eVar = c1eVar;
        } else {
            x0e x0eVar2 = new x0e();
            x0eVar2.hash = (int) j;
            x0eVar = x0eVar2;
        }
        ConnectionsManager.getInstance(i).sendRequest(x0eVar, new ij7(u81Var, b));
    }

    @Override // v81
    public final void g(int i, Object obj, Object obj2) {
        cn7.c0(i).a.b(new n19(i, obj2, obj, (byte) 20));
    }
}
