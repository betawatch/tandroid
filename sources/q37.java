// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q37 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ef7 c;
    public final /* synthetic */ uh7 d;
    public final /* synthetic */ x37 e;

    public q37(x37 x37Var, String str, String str2, ef7 ef7Var, uh7 uh7Var) {
        this.e = x37Var;
        this.a = str;
        this.b = str2;
        this.c = ef7Var;
        this.d = uh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x37 x37Var = this.e;
        if (x37Var.z0 == this) {
            x37Var.z0 = null;
            TLRPC.User user = x37Var.x0;
            if (user != null || x37Var.w0) {
                if (x37Var.w0) {
                    return;
                }
                x37Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            x37Var.r0 = str;
            ef7 ef7Var = this.c;
            TLObject c2 = ef7Var.c2(str);
            if (c2 instanceof TLRPC.User) {
                x37Var.R((TLRPC.User) c2);
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = x37Var.r0;
            x37Var.u0 = ConnectionsManager.getInstance(x37Var.f).sendRequest(tL_contacts_resolveUsername, new au0((Object) this, str, (Object) ef7Var, (Object) this.d, (byte) 9));
        }
    }
}
