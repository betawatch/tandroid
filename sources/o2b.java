// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2b b;

    public /* synthetic */ o2b(q2b q2bVar, byte b) {
        this.a = b;
        this.b = q2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q2b q2bVar = this.b;
        switch (b) {
            case 0:
                s2b s2bVar = q2bVar.a;
                if (s2bVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = q2bVar.a("background");
                    if (!s2bVar.g && s2bVar.e()) {
                        s2bVar.c(a);
                        s2bVar.j();
                        break;
                    }
                }
                break;
            case 1:
                q2bVar.b = null;
                q2bVar.c = 0;
                if (q2bVar.d != null) {
                    Utilities.d.a(q2bVar.d);
                    q2bVar.d = null;
                }
                s2b s2bVar2 = q2bVar.a;
                s2bVar2.i = null;
                s2bVar2.f = 0;
                s2bVar2.e = 0;
                if (!s2bVar2.g) {
                    s2bVar2.a();
                    break;
                }
                break;
            case 2:
                q2bVar.d = null;
                s2b s2bVar3 = q2bVar.a;
                if (s2bVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = q2bVar.a("subscription_changed");
                    if (!s2bVar3.g && s2bVar3.e()) {
                        s2bVar3.c(a2);
                        s2bVar3.j();
                        break;
                    }
                }
                break;
            default:
                q2bVar.a.i = q2bVar.a("login");
                break;
        }
    }
}
