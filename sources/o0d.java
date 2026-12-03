// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                        ol.u1(l7Var);
                        s0dVar.m0(null, user);
                        break;
                    } else {
                        ol.d3(new p0d(s0dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
