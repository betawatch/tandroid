// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jfd implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nfd b;

    public /* synthetic */ jfd(nfd nfdVar, byte b) {
        this.a = b;
        this.b = nfdVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        nfd nfdVar = this.b;
        switch (b) {
            case 0:
                nfdVar.m0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!nfdVar.isFinished && (n7Var = nfdVar.R) != null) {
                    if (user != null) {
                        cm.w1(n7Var);
                        nfdVar.t0(null, user);
                        break;
                    } else {
                        cm.f3(new kfd(nfdVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
