// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class q77 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ mj7 c;
    public final /* synthetic */ am7 d;
    public final /* synthetic */ x77 e;

    public q77(x77 x77Var, String str, String str2, mj7 mj7Var, am7 am7Var) {
        this.e = x77Var;
        this.a = str;
        this.b = str2;
        this.c = mj7Var;
        this.d = am7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x77 x77Var = this.e;
        if (x77Var.z0 == this) {
            x77Var.z0 = null;
            TLRPC.User user = x77Var.x0;
            if (user != null || x77Var.w0) {
                if (x77Var.w0) {
                    return;
                }
                x77Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            x77Var.r0 = str;
            mj7 mj7Var = this.c;
            TLObject c2 = mj7Var.c2(str);
            if (c2 instanceof TLRPC.User) {
                x77Var.R((TLRPC.User) c2);
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = x77Var.r0;
            x77Var.u0 = ConnectionsManager.getInstance(x77Var.f).sendRequest(tL_contacts_resolveUsername, new jv0((Object) this, str, (Object) mj7Var, (Object) this.d, (byte) 9));
        }
    }
}
