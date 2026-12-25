// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ge7 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ cq7 c;
    public final /* synthetic */ qs7 d;
    public final /* synthetic */ ne7 e;

    public ge7(ne7 ne7Var, String str, String str2, cq7 cq7Var, qs7 qs7Var) {
        this.e = ne7Var;
        this.a = str;
        this.b = str2;
        this.c = cq7Var;
        this.d = qs7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ne7 ne7Var = this.e;
        if (ne7Var.C0 == this) {
            ne7Var.C0 = null;
            TLRPC.User user = ne7Var.A0;
            if (user != null || ne7Var.z0) {
                if (ne7Var.z0) {
                    return;
                }
                ne7Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            ne7Var.u0 = str;
            cq7 cq7Var = this.c;
            TLObject g2 = cq7Var.g2(str);
            if (g2 instanceof TLRPC.User) {
                ne7Var.R((TLRPC.User) g2);
                return;
            }
            TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
            tLMethod_contacts_resolveUsername.username = ne7Var.u0;
            ne7Var.x0 = ConnectionsManager.getInstance(ne7Var.f).sendRequest(tLMethod_contacts_resolveUsername, new vw0((Object) this, str, (Object) cq7Var, (Object) this.d, (byte) 9));
        }
    }
}
