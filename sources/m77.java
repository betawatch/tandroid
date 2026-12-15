// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class m77 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ij7 c;
    public final /* synthetic */ wl7 d;
    public final /* synthetic */ t77 e;

    public m77(t77 t77Var, String str, String str2, ij7 ij7Var, wl7 wl7Var) {
        this.e = t77Var;
        this.a = str;
        this.b = str2;
        this.c = ij7Var;
        this.d = wl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t77 t77Var = this.e;
        if (t77Var.z0 == this) {
            t77Var.z0 = null;
            TLRPC.User user = t77Var.x0;
            if (user != null || t77Var.w0) {
                if (t77Var.w0) {
                    return;
                }
                t77Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            t77Var.r0 = str;
            ij7 ij7Var = this.c;
            TLObject c2 = ij7Var.c2(str);
            if (c2 instanceof TLRPC.User) {
                t77Var.R((TLRPC.User) c2);
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = t77Var.r0;
            t77Var.u0 = ConnectionsManager.getInstance(t77Var.f).sendRequest(tL_contacts_resolveUsername, new jv0((Object) this, str, (Object) ij7Var, (Object) this.d, (byte) 9));
        }
    }
}
