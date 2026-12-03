// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o0d implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s0d b;

    public /* synthetic */ o0d(s0d s0dVar, byte b) {
        this.a = b;
        this.b = s0dVar;
    }

    @Override // qic
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        s0d s0dVar = this.b;
        switch (b) {
            case 0:
                s0dVar.f0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!s0dVar.isFinished && (l7Var = s0dVar.O) != null) {
                    if (user != null) {
                        pl.v1(l7Var);
                        s0dVar.m0(null, user);
                        break;
                    } else {
                        pl.e3(new p0d(s0dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
