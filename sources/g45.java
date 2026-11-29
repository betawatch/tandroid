// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g45 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g45(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                v45 v45Var = (v45) this.d;
                kfc kfcVar = (kfc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    ht2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.P(sb.toString());
                    Utilities.d.c(new j45(cVar, z, v45Var, proofchallenge, currentTime, kfcVar));
                    break;
                } else {
                    v45Var.close();
                    kfcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                s65 s65Var = (s65) this.c;
                gu guVar = (gu) this.d;
                o65 o65Var = (o65) this.e;
                boolean z2 = this.b;
                v45 v45Var2 = (v45) obj;
                String str = (String) obj2;
                if (v45Var2 != null && str == null) {
                    v45 b = v45Var2.b();
                    i45 i45Var = new i45(b, guVar, (byte) 5);
                    String str2 = o65Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = o65Var.a;
                    if (!"sendTransaction".equals(str2) || !ye7.t1(s65Var.a).Y3.contains(s65.k(tonconnectsession.id, o65Var.b).concat(".transfer"))) {
                        k65 k65Var = new k65(s65Var, o65Var, i45Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            s65Var.f.sendRequestTyped(tonconnectregisterkey, new lc((byte) 0), new nv0((Object) i45Var, (Object) b, (Object) o65Var, (Object) k65Var, (byte) 10));
                            break;
                        } else {
                            k65Var.a(null);
                            break;
                        }
                    } else {
                        s65Var.B(o65Var, b, i45Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    guVar.a(str);
                    break;
                }
                break;
        }
    }
}
