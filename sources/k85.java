// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k85 implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k85(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                z85 z85Var = (z85) this.d;
                smc smcVar = (smc) this.e;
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
                    Utilities.d.b(new n85(cVar, z, z85Var, proofchallenge, currentTime, smcVar));
                    break;
                } else {
                    z85Var.close();
                    smcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                fb5 fb5Var = (fb5) this.c;
                rd rdVar = (rd) this.d;
                bb5 bb5Var = (bb5) this.e;
                boolean z2 = this.b;
                z85 z85Var2 = (z85) obj;
                String str = (String) obj2;
                if (z85Var2 != null && str == null) {
                    z85 b = z85Var2.b();
                    m85 m85Var = new m85(b, rdVar, (byte) 6);
                    String str2 = bb5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = bb5Var.a;
                    if (!"sendTransaction".equals(str2) || !mj7.s1(fb5Var.a).a4.contains(fb5.k(tonconnectsession.id, bb5Var.b).concat(".transfer"))) {
                        xa5 xa5Var = new xa5(fb5Var, bb5Var, m85Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            fb5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new wv0((Object) m85Var, (Object) b, (Object) bb5Var, (Object) xa5Var, (byte) 10));
                            break;
                        } else {
                            xa5Var.a(null);
                            break;
                        }
                    } else {
                        fb5Var.B(bb5Var, b, m85Var);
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
