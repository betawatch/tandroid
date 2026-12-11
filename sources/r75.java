// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r75 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ r75(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                g85 g85Var = (g85) this.d;
                qkc qkcVar = (qkc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    ku2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.S(sb.toString());
                    Utilities.d.b(new u75(cVar, z, g85Var, proofchallenge, currentTime, qkcVar));
                    break;
                } else {
                    g85Var.close();
                    qkcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                la5 la5Var = (la5) this.c;
                qd qdVar = (qd) this.d;
                ha5 ha5Var = (ha5) this.e;
                boolean z2 = this.b;
                g85 g85Var2 = (g85) obj;
                String str = (String) obj2;
                if (g85Var2 != null && str == null) {
                    g85 b = g85Var2.b();
                    t75 t75Var = new t75(b, qdVar, (byte) 6);
                    String str2 = ha5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = ha5Var.a;
                    if (!"sendTransaction".equals(str2) || !li7.s1(la5Var.a).a4.contains(la5.k(tonconnectsession.id, ha5Var.b).concat(".transfer"))) {
                        da5 da5Var = new da5(la5Var, ha5Var, t75Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            la5Var.f.sendRequestTyped(tonconnectregisterkey, new sc((byte) 0), new wv0((Object) t75Var, (Object) b, (Object) ha5Var, (Object) da5Var, (byte) 10));
                            break;
                        } else {
                            da5Var.a(null);
                            break;
                        }
                    } else {
                        la5Var.B(ha5Var, b, t75Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    qdVar.a(str);
                    break;
                }
                break;
        }
    }
}
