// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class aa5 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ aa5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                pa5 pa5Var = (pa5) this.d;
                nbf nbfVar = (nbf) this.e;
                boolean z = this.b;
                zld zldVar = (zld) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (zldVar != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    eu2.w(sb, zldVar.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(zldVar.expires - currentTime);
                    sb.append("s");
                    c.V(sb.toString());
                    Utilities.d.b(new da5(cVar, z, pa5Var, zldVar, currentTime, nbfVar));
                    break;
                } else {
                    pa5Var.close();
                    nbfVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                uc5 uc5Var = (uc5) this.c;
                xi7 xi7Var = (xi7) this.d;
                rc5 rc5Var = (rc5) this.e;
                boolean z2 = this.b;
                pa5 pa5Var2 = (pa5) obj;
                String str = (String) obj2;
                if (pa5Var2 != null && str == null) {
                    pa5 b = pa5Var2.b();
                    ca5 ca5Var = new ca5(b, xi7Var, (byte) 7);
                    String str2 = rc5Var.e;
                    lvc lvcVar = rc5Var.a;
                    if (!"sendTransaction".equals(str2) || !mk7.w1(uc5Var.a).d4.contains(uc5.k(lvcVar.id, rc5Var.b).concat(".transfer"))) {
                        mc5 mc5Var = new mc5(uc5Var, rc5Var, ca5Var, z2, b);
                        if (!lvcVar.closed) {
                            jfe jfeVar = new jfe();
                            jfeVar.session_id = lvcVar.id;
                            jfeVar.client_id = lvcVar.client_id;
                            uc5Var.f.sendRequestTyped(jfeVar, new lc((byte) 0), new ew0((Object) ca5Var, (Object) b, (Object) rc5Var, (Object) mc5Var, (byte) 10));
                            break;
                        } else {
                            mc5Var.a(null);
                            break;
                        }
                    } else {
                        uc5Var.B(rc5Var, b, ca5Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    xi7Var.a(str);
                    break;
                }
                break;
        }
    }
}
