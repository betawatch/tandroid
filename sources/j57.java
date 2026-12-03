// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class j57 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ah7 c;
    public final /* synthetic */ pj7 d;
    public final /* synthetic */ q57 e;

    public j57(q57 q57Var, String str, String str2, ah7 ah7Var, pj7 pj7Var) {
        this.e = q57Var;
        this.a = str;
        this.b = str2;
        this.c = ah7Var;
        this.d = pj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q57 q57Var = this.e;
        if (q57Var.z0 == this) {
            q57Var.z0 = null;
            TLRPC.User user = q57Var.x0;
            if (user != null || q57Var.w0) {
                if (q57Var.w0) {
                    return;
                }
                q57Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            q57Var.r0 = str;
            ah7 ah7Var = this.c;
            TLObject c2 = ah7Var.c2(str);
            if (c2 instanceof TLRPC.User) {
                q57Var.R((TLRPC.User) c2);
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = q57Var.r0;
            q57Var.u0 = ConnectionsManager.getInstance(q57Var.f).sendRequest(tL_contacts_resolveUsername, new zu0((Object) this, str, (Object) ah7Var, (Object) this.d, (byte) 9));
        }
    }
}
