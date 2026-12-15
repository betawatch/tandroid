// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b5d implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f5d b;

    public /* synthetic */ b5d(f5d f5dVar, byte b) {
        this.a = b;
        this.b = f5dVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        f5d f5dVar = this.b;
        switch (b) {
            case 0:
                f5dVar.g0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!f5dVar.isFinished && (n7Var = f5dVar.O) != null) {
                    if (user != null) {
                        bm.w1(n7Var);
                        f5dVar.n0(null, user);
                        break;
                    } else {
                        bm.f3(new c5d(f5dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
