// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t57 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ kh7 c;
    public final /* synthetic */ ak7 d;
    public final /* synthetic */ a67 e;

    public t57(a67 a67Var, String str, String str2, kh7 kh7Var, ak7 ak7Var) {
        this.e = a67Var;
        this.a = str;
        this.b = str2;
        this.c = kh7Var;
        this.d = ak7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a67 a67Var = this.e;
        if (a67Var.z0 == this) {
            a67Var.z0 = null;
            TLRPC.User user = a67Var.x0;
            if (user != null || a67Var.w0) {
                if (a67Var.w0) {
                    return;
                }
                a67Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            a67Var.r0 = str;
            kh7 kh7Var = this.c;
            TLObject c2 = kh7Var.c2(str);
            if (c2 instanceof TLRPC.User) {
                a67Var.R((TLRPC.User) c2);
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = a67Var.r0;
            a67Var.u0 = ConnectionsManager.getInstance(a67Var.f).sendRequest(tL_contacts_resolveUsername, new zu0((Object) this, str, (Object) kh7Var, (Object) this.d, (byte) 9));
        }
    }
}
