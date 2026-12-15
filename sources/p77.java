// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class p77 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ lj7 c;
    public final /* synthetic */ zl7 d;
    public final /* synthetic */ w77 e;

    public p77(w77 w77Var, String str, String str2, lj7 lj7Var, zl7 zl7Var) {
        this.e = w77Var;
        this.a = str;
        this.b = str2;
        this.c = lj7Var;
        this.d = zl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w77 w77Var = this.e;
        if (w77Var.z0 == this) {
            w77Var.z0 = null;
            TLRPC.User user = w77Var.x0;
            if (user != null || w77Var.w0) {
                if (w77Var.w0) {
                    return;
                }
                w77Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            w77Var.r0 = str;
            lj7 lj7Var = this.c;
            TLObject c2 = lj7Var.c2(str);
            if (c2 instanceof TLRPC.User) {
                w77Var.R((TLRPC.User) c2);
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = w77Var.r0;
            w77Var.u0 = ConnectionsManager.getInstance(w77Var.f).sendRequest(tL_contacts_resolveUsername, new jv0((Object) this, str, (Object) lj7Var, (Object) this.d, (byte) 9));
        }
    }
}
