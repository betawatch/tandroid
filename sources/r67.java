// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r67 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ li7 c;
    public final /* synthetic */ zk7 d;
    public final /* synthetic */ y67 e;

    public r67(y67 y67Var, String str, String str2, li7 li7Var, zk7 zk7Var) {
        this.e = y67Var;
        this.a = str;
        this.b = str2;
        this.c = li7Var;
        this.d = zk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y67 y67Var = this.e;
        if (y67Var.z0 == this) {
            y67Var.z0 = null;
            TLRPC.User user = y67Var.x0;
            if (user != null || y67Var.w0) {
                if (y67Var.w0) {
                    return;
                }
                y67Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            y67Var.r0 = str;
            li7 li7Var = this.c;
            TLObject c2 = li7Var.c2(str);
            if (c2 instanceof TLRPC.User) {
                y67Var.R((TLRPC.User) c2);
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = y67Var.r0;
            y67Var.u0 = ConnectionsManager.getInstance(y67Var.f).sendRequest(tL_contacts_resolveUsername, new jv0((Object) this, str, (Object) li7Var, (Object) this.d, (byte) 9));
        }
    }
}
