// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class i57 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zg7 c;
    public final /* synthetic */ pj7 d;
    public final /* synthetic */ p57 e;

    public i57(p57 p57Var, String str, String str2, zg7 zg7Var, pj7 pj7Var) {
        this.e = p57Var;
        this.a = str;
        this.b = str2;
        this.c = zg7Var;
        this.d = pj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p57 p57Var = this.e;
        if (p57Var.z0 == this) {
            p57Var.z0 = null;
            TLRPC.User user = p57Var.x0;
            if (user != null || p57Var.w0) {
                if (p57Var.w0) {
                    return;
                }
                p57Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            p57Var.r0 = str;
            zg7 zg7Var = this.c;
            TLObject c2 = zg7Var.c2(str);
            if (c2 instanceof TLRPC.User) {
                p57Var.R((TLRPC.User) c2);
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = p57Var.r0;
            p57Var.u0 = ConnectionsManager.getInstance(p57Var.f).sendRequest(tL_contacts_resolveUsername, new yu0((Object) this, str, (Object) zg7Var, (Object) this.d, (byte) 9));
        }
    }
}
