// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d55 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d55(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                r55 r55Var = (r55) this.d;
                ohc ohcVar = (ohc) this.e;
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
                    Utilities.d.c(new f55(cVar, z, r55Var, proofchallenge, currentTime, ohcVar));
                    break;
                } else {
                    r55Var.close();
                    ohcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                x75 x75Var = (x75) this.c;
                et etVar = (et) this.d;
                t75 t75Var = (t75) this.e;
                boolean z2 = this.b;
                r55 r55Var2 = (r55) obj;
                String str = (String) obj2;
                if (r55Var2 != null && str == null) {
                    r55 b = r55Var2.b();
                    z55 z55Var = new z55(b, etVar, (byte) 5);
                    String str2 = t75Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = t75Var.a;
                    if (!"sendTransaction".equals(str2) || !fg7.s1(x75Var.a).Y3.contains(x75.k(tonconnectsession.id, t75Var.b).concat(".transfer"))) {
                        p75 p75Var = new p75(x75Var, t75Var, z55Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            x75Var.f.sendRequestTyped(tonconnectregisterkey, new hc((byte) 0), new zu0((Object) z55Var, (Object) b, (Object) t75Var, (Object) p75Var, (byte) 10));
                            break;
                        } else {
                            p75Var.a(null);
                            break;
                        }
                    } else {
                        x75Var.B(t75Var, b, z55Var);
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
