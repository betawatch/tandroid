// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class u87 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ pk7 c;
    public final /* synthetic */ en7 d;
    public final /* synthetic */ b97 e;

    public u87(b97 b97Var, String str, String str2, pk7 pk7Var, en7 en7Var) {
        this.e = b97Var;
        this.a = str;
        this.b = str2;
        this.c = pk7Var;
        this.d = en7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b97 b97Var = this.e;
        if (b97Var.z0 == this) {
            b97Var.z0 = null;
            TLRPC.User user = b97Var.x0;
            if (user != null || b97Var.w0) {
                if (b97Var.w0) {
                    return;
                }
                b97Var.T(true, user, this.a, "");
                return;
            }
            String str = this.b;
            b97Var.r0 = str;
            pk7 pk7Var = this.c;
            TLObject e2 = pk7Var.e2(str);
            if (e2 instanceof TLRPC.User) {
                b97Var.R((TLRPC.User) e2);
                return;
            }
            TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
            tLMethod_contacts_resolveUsername.username = b97Var.r0;
            b97Var.u0 = ConnectionsManager.getInstance(b97Var.f).sendRequest(tLMethod_contacts_resolveUsername, new fv0((Object) this, str, (Object) pk7Var, (Object) this.d, (byte) 9));
        }
    }
}
