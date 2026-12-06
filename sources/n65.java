// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class n65 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n65(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                b75 b75Var = (b75) this.d;
                fkc fkcVar = (fkc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    gu2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.S(sb.toString());
                    Utilities.d.b(new p65(cVar, z, b75Var, proofchallenge, currentTime, fkcVar));
                    break;
                } else {
                    b75Var.close();
                    fkcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                h95 h95Var = (h95) this.c;
                yt ytVar = (yt) this.d;
                d95 d95Var = (d95) this.e;
                boolean z2 = this.b;
                b75 b75Var2 = (b75) obj;
                String str = (String) obj2;
                if (b75Var2 != null && str == null) {
                    b75 b = b75Var2.b();
                    j75 j75Var = new j75(b, ytVar, (byte) 5);
                    String str2 = d95Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = d95Var.a;
                    if (!"sendTransaction".equals(str2) || !qh7.s1(h95Var.a).a4.contains(h95.k(tonconnectsession.id, d95Var.b).concat(".transfer"))) {
                        z85 z85Var = new z85(h95Var, d95Var, j75Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            h95Var.f.sendRequestTyped(tonconnectregisterkey, new sc((byte) 0), new rv0((Object) j75Var, (Object) b, (Object) d95Var, (Object) z85Var, (byte) 10));
                            break;
                        } else {
                            z85Var.a(null);
                            break;
                        }
                    } else {
                        h95Var.B(d95Var, b, j75Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    ytVar.a(str);
                    break;
                }
                break;
        }
    }
}
