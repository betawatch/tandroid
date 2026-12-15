// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n4d implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r4d b;

    public /* synthetic */ n4d(r4d r4dVar, byte b) {
        this.a = b;
        this.b = r4dVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        r4d r4dVar = this.b;
        switch (b) {
            case 0:
                r4dVar.g0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!r4dVar.isFinished && (n7Var = r4dVar.O) != null) {
                    if (user != null) {
                        bm.w1(n7Var);
                        r4dVar.n0(null, user);
                        break;
                    } else {
                        bm.f3(new o4d(r4dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
