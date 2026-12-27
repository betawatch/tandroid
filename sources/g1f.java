// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g1f implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k1f b;

    public /* synthetic */ g1f(k1f k1fVar, byte b) {
        this.a = b;
        this.b = k1fVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        k1f k1fVar = this.b;
        switch (b) {
            case 0:
                k1fVar.n0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!k1fVar.isFinished && (n7Var = k1fVar.R) != null) {
                    if (user != null) {
                        an.x1(n7Var);
                        k1fVar.u0(null, user);
                        break;
                    } else {
                        an.h3(new h1f(k1fVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
