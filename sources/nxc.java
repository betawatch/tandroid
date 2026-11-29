// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nxc implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rxc b;

    public /* synthetic */ nxc(rxc rxcVar, byte b) {
        this.a = b;
        this.b = rxcVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        l7 l7Var;
        byte b = this.a;
        rxc rxcVar = this.b;
        switch (b) {
            case 0:
                rxcVar.f0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!rxcVar.isFinished && (l7Var = rxcVar.O) != null) {
                    if (user != null) {
                        hm.t1(l7Var);
                        rxcVar.m0(null, user);
                        break;
                    } else {
                        hm.c3(new oxc(rxcVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
