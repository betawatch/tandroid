// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad5 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ad5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                pd5 pd5Var = (pd5) this.d;
                rvc rvcVar = (rvc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    xv2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.S(sb.toString());
                    Utilities.d.b(new dd5(cVar, z, pd5Var, proofchallenge, currentTime, rvcVar));
                    break;
                } else {
                    pd5Var.close();
                    rvcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                wf5 wf5Var = (wf5) this.c;
                sd sdVar = (sd) this.d;
                sf5 sf5Var = (sf5) this.e;
                boolean z2 = this.b;
                pd5 pd5Var2 = (pd5) obj;
                String str = (String) obj2;
                if (pd5Var2 != null && str == null) {
                    pd5 b = pd5Var2.b();
                    cd5 cd5Var = new cd5(b, sdVar, (byte) 6);
                    String str2 = sf5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = sf5Var.a;
                    if (!"sendTransaction".equals(str2) || !ep7.s1(wf5Var.a).d4.contains(wf5.k(tonconnectsession.id, sf5Var.b).concat(".transfer"))) {
                        of5 of5Var = new of5(wf5Var, sf5Var, cd5Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            wf5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new kw0((Object) cd5Var, (Object) b, (Object) sf5Var, (Object) of5Var, (byte) 10));
                            break;
                        } else {
                            of5Var.a(null);
                            break;
                        }
                    } else {
                        wf5Var.B(sf5Var, b, cd5Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    sdVar.a(str);
                    break;
                }
                break;
        }
    }
}
