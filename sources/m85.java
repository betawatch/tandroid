// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m85 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m85(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                b95 b95Var = (b95) this.d;
                vmc vmcVar = (vmc) this.e;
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
                    Utilities.d.b(new p85(cVar, z, b95Var, proofchallenge, currentTime, vmcVar));
                    break;
                } else {
                    b95Var.close();
                    vmcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                ib5 ib5Var = (ib5) this.c;
                rd rdVar = (rd) this.d;
                eb5 eb5Var = (eb5) this.e;
                boolean z2 = this.b;
                b95 b95Var2 = (b95) obj;
                String str = (String) obj2;
                if (b95Var2 != null && str == null) {
                    b95 b = b95Var2.b();
                    o85 o85Var = new o85(b, rdVar, (byte) 6);
                    String str2 = eb5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = eb5Var.a;
                    if (!"sendTransaction".equals(str2) || !oj7.s1(ib5Var.a).a4.contains(ib5.k(tonconnectsession.id, eb5Var.b).concat(".transfer"))) {
                        ab5 ab5Var = new ab5(ib5Var, eb5Var, o85Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            ib5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new wv0((Object) o85Var, (Object) b, (Object) eb5Var, (Object) ab5Var, (byte) 10));
                            break;
                        } else {
                            ab5Var.a(null);
                            break;
                        }
                    } else {
                        ib5Var.B(eb5Var, b, o85Var);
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
