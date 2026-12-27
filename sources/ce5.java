// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ce5 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ce5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                re5 re5Var = (re5) this.d;
                jhe jheVar = (jhe) this.e;
                boolean z = this.b;
                wqc wqcVar = (wqc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (wqcVar != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    sw2.w(sb, wqcVar.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(wqcVar.expires - currentTime);
                    sb.append("s");
                    c.V(sb.toString());
                    Utilities.d.b(new fe5(cVar, z, re5Var, wqcVar, currentTime, jheVar));
                    break;
                } else {
                    re5Var.close();
                    jheVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                wg5 wg5Var = (wg5) this.c;
                vo7 vo7Var = (vo7) this.d;
                tg5 tg5Var = (tg5) this.e;
                boolean z2 = this.b;
                re5 re5Var2 = (re5) obj;
                String str = (String) obj2;
                if (re5Var2 != null && str == null) {
                    re5 b = re5Var2.b();
                    ee5 ee5Var = new ee5(b, vo7Var, (byte) 8);
                    String str2 = tg5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = tg5Var.a;
                    if (!"sendTransaction".equals(str2) || !kq7.w1(wg5Var.a).d4.contains(wg5.k(tonconnectsession.id, tg5Var.b).concat(".transfer"))) {
                        pg5 pg5Var = new pg5(wg5Var, tg5Var, ee5Var, z2, b);
                        if (!tonconnectsession.closed) {
                            ukd ukdVar = new ukd();
                            ukdVar.session_id = tonconnectsession.id;
                            ukdVar.client_id = tonconnectsession.client_id;
                            wg5Var.f.sendRequestTyped(ukdVar, new oc((byte) 0), new ex0((Object) ee5Var, (Object) b, (Object) tg5Var, (Object) pg5Var, (byte) 10));
                            break;
                        } else {
                            pg5Var.a(null);
                            break;
                        }
                    } else {
                        wg5Var.B(tg5Var, b, ee5Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    vo7Var.a(str);
                    break;
                }
        }
    }
}
