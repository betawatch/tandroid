// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l35 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ l35(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                z35 z35Var = (z35) this.d;
                zec zecVar = (zec) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    ks2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.P(sb.toString());
                    Utilities.d.c(new n35(cVar, z, z35Var, proofchallenge, currentTime, zecVar));
                    break;
                } else {
                    z35Var.close();
                    zecVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                x55 x55Var = (x55) this.c;
                ft ftVar = (ft) this.d;
                t55 t55Var = (t55) this.e;
                boolean z2 = this.b;
                z35 z35Var2 = (z35) obj;
                String str = (String) obj2;
                if (z35Var2 != null && str == null) {
                    z35 b = z35Var2.b();
                    s45 s45Var = new s45(b, ftVar, (byte) 4);
                    String str2 = t55Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = t55Var.a;
                    if (!"sendTransaction".equals(str2) || !ce7.s1(x55Var.a).Y3.contains(x55.k(tonconnectsession.id, t55Var.b).concat(".transfer"))) {
                        p55 p55Var = new p55(x55Var, t55Var, s45Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            x55Var.f.sendRequestTyped(tonconnectregisterkey, new hc((byte) 0), new nu0((Object) s45Var, (Object) b, (Object) t55Var, (Object) p55Var, (byte) 10));
                            break;
                        } else {
                            p55Var.a(null);
                            break;
                        }
                    } else {
                        x55Var.B(t55Var, b, s45Var);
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
