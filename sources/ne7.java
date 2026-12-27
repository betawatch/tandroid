// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ne7 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ kq7 c;
    public final /* synthetic */ at7 d;
    public final /* synthetic */ ue7 e;

    public ne7(ue7 ue7Var, String str, String str2, kq7 kq7Var, at7 at7Var) {
        this.e = ue7Var;
        this.a = str;
        this.b = str2;
        this.c = kq7Var;
        this.d = at7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ue7 ue7Var = this.e;
        if (ue7Var.C0 == this) {
            ue7Var.C0 = null;
            TLRPC.User user = ue7Var.A0;
            if (user != null || ue7Var.z0) {
                if (ue7Var.z0) {
                    return;
                }
                ue7Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            ue7Var.u0 = str;
            kq7 kq7Var = this.c;
            TLObject g2 = kq7Var.g2(str);
            if (g2 instanceof TLRPC.User) {
                ue7Var.R((TLRPC.User) g2);
                return;
            }
            n1d n1dVar = new n1d();
            n1dVar.username = ue7Var.u0;
            ue7Var.x0 = ConnectionsManager.getInstance(ue7Var.f).sendRequest(n1dVar, new rw0((Object) this, str, (Object) kq7Var, (Object) this.d, (byte) 9));
        }
    }
}
