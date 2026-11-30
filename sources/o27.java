// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o27 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ce7 c;
    public final /* synthetic */ rg7 d;
    public final /* synthetic */ v27 e;

    public o27(v27 v27Var, String str, String str2, ce7 ce7Var, rg7 rg7Var) {
        this.e = v27Var;
        this.a = str;
        this.b = str2;
        this.c = ce7Var;
        this.d = rg7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v27 v27Var = this.e;
        if (v27Var.z0 == this) {
            v27Var.z0 = null;
            TLRPC.User user = v27Var.x0;
            if (user != null || v27Var.w0) {
                if (v27Var.w0) {
                    return;
                }
                v27Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            v27Var.r0 = str;
            ce7 ce7Var = this.c;
            TLObject c2 = ce7Var.c2(str);
            if (c2 instanceof TLRPC.User) {
                v27Var.R((TLRPC.User) c2);
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = v27Var.r0;
            v27Var.u0 = ConnectionsManager.getInstance(v27Var.f).sendRequest(tL_contacts_resolveUsername, new au0((Object) this, str, (Object) ce7Var, (Object) this.d, (byte) 9));
        }
    }
}
