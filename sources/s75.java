// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s75 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ s75(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                h85 h85Var = (h85) this.d;
                zkc zkcVar = (zkc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    lu2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.S(sb.toString());
                    Utilities.d.b(new v75(cVar, z, h85Var, proofchallenge, currentTime, zkcVar));
                    break;
                } else {
                    h85Var.close();
                    zkcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                ma5 ma5Var = (ma5) this.c;
                rd rdVar = (rd) this.d;
                ia5 ia5Var = (ia5) this.e;
                boolean z2 = this.b;
                h85 h85Var2 = (h85) obj;
                String str = (String) obj2;
                if (h85Var2 != null && str == null) {
                    h85 b = h85Var2.b();
                    u75 u75Var = new u75(b, rdVar, (byte) 6);
                    String str2 = ia5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = ia5Var.a;
                    if (!"sendTransaction".equals(str2) || !xi7.s1(ma5Var.a).a4.contains(ma5.k(tonconnectsession.id, ia5Var.b).concat(".transfer"))) {
                        ea5 ea5Var = new ea5(ma5Var, ia5Var, u75Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            ma5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new wv0((Object) u75Var, (Object) b, (Object) ia5Var, (Object) ea5Var, (byte) 10));
                            break;
                        } else {
                            ea5Var.a(null);
                            break;
                        }
                    } else {
                        ma5Var.B(ia5Var, b, u75Var);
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
