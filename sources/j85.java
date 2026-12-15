// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j85 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ j85(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                y85 y85Var = (y85) this.d;
                qmc qmcVar = (qmc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    zu2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.S(sb.toString());
                    Utilities.d.b(new m85(cVar, z, y85Var, proofchallenge, currentTime, qmcVar));
                    break;
                } else {
                    y85Var.close();
                    qmcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                eb5 eb5Var = (eb5) this.c;
                rd rdVar = (rd) this.d;
                ab5 ab5Var = (ab5) this.e;
                boolean z2 = this.b;
                y85 y85Var2 = (y85) obj;
                String str = (String) obj2;
                if (y85Var2 != null && str == null) {
                    y85 b = y85Var2.b();
                    l85 l85Var = new l85(b, rdVar, (byte) 6);
                    String str2 = ab5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = ab5Var.a;
                    if (!"sendTransaction".equals(str2) || !lj7.s1(eb5Var.a).a4.contains(eb5.k(tonconnectsession.id, ab5Var.b).concat(".transfer"))) {
                        wa5 wa5Var = new wa5(eb5Var, ab5Var, l85Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            eb5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new wv0((Object) l85Var, (Object) b, (Object) ab5Var, (Object) wa5Var, (byte) 10));
                            break;
                        } else {
                            wa5Var.a(null);
                            break;
                        }
                    } else {
                        eb5Var.B(ab5Var, b, l85Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    rdVar.a(str);
                    break;
                }
                break;
        }
    }
}
