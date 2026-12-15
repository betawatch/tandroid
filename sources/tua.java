// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class tua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vua b;

    public /* synthetic */ tua(vua vuaVar, byte b) {
        this.a = b;
        this.b = vuaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vua vuaVar = this.b;
        switch (b) {
            case 0:
                xua xuaVar = vuaVar.a;
                if (xuaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = vuaVar.a("background");
                    if (!xuaVar.g && xuaVar.e()) {
                        xuaVar.c(a);
                        xuaVar.j();
                        break;
                    }
                }
                break;
            case 1:
                vuaVar.b = null;
                vuaVar.c = 0;
                if (vuaVar.d != null) {
                    Utilities.d.a(vuaVar.d);
                    vuaVar.d = null;
                }
                xua xuaVar2 = vuaVar.a;
                xuaVar2.i = null;
                xuaVar2.f = 0;
                xuaVar2.e = 0;
                if (!xuaVar2.g) {
                    xuaVar2.a();
                    break;
                }
                break;
            case 2:
                vuaVar.d = null;
                xua xuaVar3 = vuaVar.a;
                if (xuaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = vuaVar.a("subscription_changed");
                    if (!xuaVar3.g && xuaVar3.e()) {
                        xuaVar3.c(a2);
                        xuaVar3.j();
                        break;
                    }
                }
                break;
            default:
                vuaVar.a.i = vuaVar.a("login");
                break;
        }
    }
}
