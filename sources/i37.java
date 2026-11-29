// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i37 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ye7 c;
    public final /* synthetic */ nh7 d;
    public final /* synthetic */ p37 e;

    public i37(p37 p37Var, String str, String str2, ye7 ye7Var, nh7 nh7Var) {
        this.e = p37Var;
        this.a = str;
        this.b = str2;
        this.c = ye7Var;
        this.d = nh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p37 p37Var = this.e;
        if (p37Var.z0 == this) {
            p37Var.z0 = null;
            TLRPC.User user = p37Var.x0;
            if (user != null || p37Var.w0) {
                if (p37Var.w0) {
                    return;
                }
                p37Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            p37Var.r0 = str;
            ye7 ye7Var = this.c;
            TLObject d2 = ye7Var.d2(str);
            if (d2 instanceof TLRPC.User) {
                p37Var.R((TLRPC.User) d2);
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = p37Var.r0;
            p37Var.u0 = ConnectionsManager.getInstance(p37Var.f).sendRequest(tL_contacts_resolveUsername, new av0((Object) this, str, (Object) ye7Var, (Object) this.d, (byte) 9));
        }
    }
}
