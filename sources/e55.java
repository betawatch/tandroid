// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e55 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e55(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                s55 s55Var = (s55) this.d;
                lhc lhcVar = (lhc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    et2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.S(sb.toString());
                    Utilities.d.c(new g55(cVar, z, s55Var, proofchallenge, currentTime, lhcVar));
                    break;
                } else {
                    s55Var.close();
                    lhcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                y75 y75Var = (y75) this.c;
                et etVar = (et) this.d;
                u75 u75Var = (u75) this.e;
                boolean z2 = this.b;
                s55 s55Var2 = (s55) obj;
                String str = (String) obj2;
                if (s55Var2 != null && str == null) {
                    s55 b = s55Var2.b();
                    a65 a65Var = new a65(b, etVar, (byte) 5);
                    String str2 = u75Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = u75Var.a;
                    if (!"sendTransaction".equals(str2) || !fg7.s1(y75Var.a).Y3.contains(y75.k(tonconnectsession.id, u75Var.b).concat(".transfer"))) {
                        q75 q75Var = new q75(y75Var, u75Var, a65Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            y75Var.f.sendRequestTyped(tonconnectregisterkey, new hc((byte) 0), new zu0((Object) a65Var, (Object) b, (Object) u75Var, (Object) q75Var, (byte) 10));
                            break;
                        } else {
                            q75Var.a(null);
                            break;
                        }
                    } else {
                        y75Var.B(u75Var, b, a65Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    etVar.a(str);
                    break;
                }
                break;
        }
    }
}
