// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class csa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ esa b;

    public /* synthetic */ csa(esa esaVar, byte b) {
        this.a = b;
        this.b = esaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        esa esaVar = this.b;
        switch (b) {
            case 0:
                gsa gsaVar = esaVar.a;
                if (gsaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = esaVar.a("background");
                    if (!gsaVar.g && gsaVar.e()) {
                        gsaVar.c(a);
                        gsaVar.j();
                        break;
                    }
                }
                break;
            case 1:
                esaVar.b = null;
                esaVar.c = 0;
                if (esaVar.d != null) {
                    Utilities.d.a(esaVar.d);
                    esaVar.d = null;
                }
                gsa gsaVar2 = esaVar.a;
                gsaVar2.i = null;
                gsaVar2.f = 0;
                gsaVar2.e = 0;
                if (!gsaVar2.g) {
                    gsaVar2.a();
                    break;
                }
                break;
            case 2:
                esaVar.d = null;
                gsa gsaVar3 = esaVar.a;
                if (gsaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = esaVar.a("subscription_changed");
                    if (!gsaVar3.g && gsaVar3.e()) {
                        gsaVar3.c(a2);
                        gsaVar3.j();
                        break;
                    }
                }
                break;
            default:
                esaVar.a.i = esaVar.a("login");
                break;
        }
    }
}
