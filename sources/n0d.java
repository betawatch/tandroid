// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n0d implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r0d b;

    public /* synthetic */ n0d(r0d r0dVar, byte b) {
        this.a = b;
        this.b = r0dVar;
    }

    @Override // pic
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        r0d r0dVar = this.b;
        switch (b) {
            case 0:
                r0dVar.f0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!r0dVar.isFinished && (l7Var = r0dVar.O) != null) {
                    if (user != null) {
                        ol.u1(l7Var);
                        r0dVar.m0(null, user);
                        break;
                    } else {
                        ol.d3(new o0d(r0dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
