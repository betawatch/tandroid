// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g45 implements ggc {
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

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                u45 u45Var = (u45) this.d;
                ggc ggcVar = (ggc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    ls2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.S(sb.toString());
                    Utilities.d.c(new i45(cVar, z, u45Var, proofchallenge, currentTime, ggcVar));
                    break;
                } else {
                    u45Var.close();
                    ggcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                a75 a75Var = (a75) this.c;
                ft ftVar = (ft) this.d;
                w65 w65Var = (w65) this.e;
                boolean z2 = this.b;
                u45 u45Var2 = (u45) obj;
                String str = (String) obj2;
                if (u45Var2 != null && str == null) {
                    u45 b = u45Var2.b();
                    c55 c55Var = new c55(b, ftVar, (byte) 5);
                    String str2 = w65Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = w65Var.a;
                    if (!"sendTransaction".equals(str2) || !ef7.s1(a75Var.a).Y3.contains(a75.k(tonconnectsession.id, w65Var.b).concat(".transfer"))) {
                        s65 s65Var = new s65(a75Var, w65Var, c55Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            a75Var.f.sendRequestTyped(tonconnectregisterkey, new ic((byte) 0), new nu0((Object) c55Var, (Object) b, (Object) w65Var, (Object) s65Var, (byte) 10));
                            break;
                        } else {
                            s65Var.a(null);
                            break;
                        }
                    } else {
                        a75Var.B(w65Var, b, c55Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    ftVar.a(str);
                    break;
                }
                break;
        }
    }
}
