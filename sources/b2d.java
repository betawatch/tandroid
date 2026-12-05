// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b2d implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f2d b;

    public /* synthetic */ b2d(f2d f2dVar, byte b) {
        this.a = b;
        this.b = f2dVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        m7 m7Var;
        byte b = this.a;
        f2d f2dVar = this.b;
        switch (b) {
            case 0:
                f2dVar.f0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!f2dVar.isFinished && (m7Var = f2dVar.O) != null) {
                    if (user != null) {
                        pl.v1(m7Var);
                        f2dVar.m0(null, user);
                        break;
                    } else {
                        pl.e3(new c2d(f2dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
