// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class be5 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ be5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                qe5 qe5Var = (qe5) this.d;
                xfe xfeVar = (xfe) this.e;
                boolean z = this.b;
                opc opcVar = (opc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (opcVar != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    rw2.w(sb, opcVar.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(opcVar.expires - currentTime);
                    sb.append("s");
                    c.V(sb.toString());
                    Utilities.d.b(new ee5(cVar, z, qe5Var, opcVar, currentTime, xfeVar));
                    break;
                } else {
                    qe5Var.close();
                    xfeVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                ug5 ug5Var = (ug5) this.c;
                ho7 ho7Var = (ho7) this.d;
                rg5 rg5Var = (rg5) this.e;
                boolean z2 = this.b;
                qe5 qe5Var2 = (qe5) obj;
                String str = (String) obj2;
                if (qe5Var2 != null && str == null) {
                    qe5 b = qe5Var2.b();
                    de5 de5Var = new de5(b, ho7Var, (byte) 8);
                    String str2 = rg5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = rg5Var.a;
                    if (!"sendTransaction".equals(str2) || !wp7.w1(ug5Var.a).d4.contains(ug5.k(tonconnectsession.id, rg5Var.b).concat(".transfer"))) {
                        ng5 ng5Var = new ng5(ug5Var, rg5Var, de5Var, z2, b);
                        if (!tonconnectsession.closed) {
                            kjd kjdVar = new kjd();
                            kjdVar.session_id = tonconnectsession.id;
                            kjdVar.client_id = tonconnectsession.client_id;
                            ug5Var.f.sendRequestTyped(kjdVar, new oc((byte) 0), new ex0((Object) de5Var, (Object) b, (Object) rg5Var, (Object) ng5Var, (byte) 10));
                            break;
                        } else {
                            ng5Var.a(null);
                            break;
                        }
                    } else {
                        ug5Var.B(rg5Var, b, de5Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    ho7Var.a(str);
                    break;
                }
        }
    }
}
