// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s77 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ oj7 c;
    public final /* synthetic */ cm7 d;
    public final /* synthetic */ z77 e;

    public s77(z77 z77Var, String str, String str2, oj7 oj7Var, cm7 cm7Var) {
        this.e = z77Var;
        this.a = str;
        this.b = str2;
        this.c = oj7Var;
        this.d = cm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z77 z77Var = this.e;
        if (z77Var.z0 == this) {
            z77Var.z0 = null;
            TLRPC.User user = z77Var.x0;
            if (user != null || z77Var.w0) {
                if (z77Var.w0) {
                    return;
                }
                z77Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            z77Var.r0 = str;
            oj7 oj7Var = this.c;
            TLObject c2 = oj7Var.c2(str);
            if (c2 instanceof TLRPC.User) {
                z77Var.R((TLRPC.User) c2);
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = z77Var.r0;
            z77Var.u0 = ConnectionsManager.getInstance(z77Var.f).sendRequest(tL_contacts_resolveUsername, new jv0((Object) this, str, (Object) oj7Var, (Object) this.d, (byte) 9));
        }
    }
}
