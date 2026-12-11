// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class t2d implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x2d b;

    public /* synthetic */ t2d(x2d x2dVar, byte b) {
        this.a = b;
        this.b = x2dVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        x2d x2dVar = this.b;
        switch (b) {
            case 0:
                x2dVar.g0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!x2dVar.isFinished && (n7Var = x2dVar.O) != null) {
                    if (user != null) {
                        am.w1(n7Var);
                        x2dVar.n0(null, user);
                        break;
                    } else {
                        am.f3(new u2d(x2dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
