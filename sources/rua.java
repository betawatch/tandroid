// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tua b;

    public /* synthetic */ rua(tua tuaVar, byte b) {
        this.a = b;
        this.b = tuaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tua tuaVar = this.b;
        switch (b) {
            case 0:
                vua vuaVar = tuaVar.a;
                if (vuaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = tuaVar.a("background");
                    if (!vuaVar.g && vuaVar.e()) {
                        vuaVar.c(a);
                        vuaVar.j();
                        break;
                    }
                }
                break;
            case 1:
                tuaVar.b = null;
                tuaVar.c = 0;
                if (tuaVar.d != null) {
                    Utilities.d.a(tuaVar.d);
                    tuaVar.d = null;
                }
                vua vuaVar2 = tuaVar.a;
                vuaVar2.i = null;
                vuaVar2.f = 0;
                vuaVar2.e = 0;
                if (!vuaVar2.g) {
                    vuaVar2.a();
                    break;
                }
                break;
            case 2:
                tuaVar.d = null;
                vua vuaVar3 = tuaVar.a;
                if (vuaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = tuaVar.a("subscription_changed");
                    if (!vuaVar3.g && vuaVar3.e()) {
                        vuaVar3.c(a2);
                        vuaVar3.j();
                        break;
                    }
                }
                break;
            default:
                tuaVar.a.i = tuaVar.a("login");
                break;
        }
    }
}
