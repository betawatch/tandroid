// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_tonConnectRegisterKey;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ge5 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ge5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                ue5 ue5Var = (ue5) this.d;
                vwc vwcVar = (vwc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    yw2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.V(sb.toString());
                    Utilities.d.b(new ie5(cVar, z, ue5Var, proofchallenge, currentTime, vwcVar));
                    break;
                } else {
                    ue5Var.close();
                    vwcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                bh5 bh5Var = (bh5) this.c;
                se seVar = (se) this.d;
                xg5 xg5Var = (xg5) this.e;
                boolean z2 = this.b;
                ue5 ue5Var2 = (ue5) obj;
                String str = (String) obj2;
                if (ue5Var2 != null && str == null) {
                    ue5 b = ue5Var2.b();
                    fe5 fe5Var = new fe5(b, seVar, (byte) 8);
                    String str2 = xg5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = xg5Var.a;
                    if (!"sendTransaction".equals(str2) || !cq7.w1(bh5Var.a).d4.contains(bh5.k(tonconnectsession.id, xg5Var.b).concat(".transfer"))) {
                        tg5 tg5Var = new tg5(bh5Var, xg5Var, fe5Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                            tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession.id;
                            tLMethod_wallet_tonConnectRegisterKey.client_id = tonconnectsession.client_id;
                            bh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new oc((byte) 0), new ix0((Object) fe5Var, (Object) b, (Object) xg5Var, (Object) tg5Var, (byte) 10));
                            break;
                        } else {
                            tg5Var.a(null);
                            break;
                        }
                    } else {
                        bh5Var.B(xg5Var, b, fe5Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    seVar.a(str);
                    break;
                }
        }
    }
}
