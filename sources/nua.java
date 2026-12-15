// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class nua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pua b;

    public /* synthetic */ nua(pua puaVar, byte b) {
        this.a = b;
        this.b = puaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pua puaVar = this.b;
        switch (b) {
            case 0:
                rua ruaVar = puaVar.a;
                if (ruaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = puaVar.a("background");
                    if (!ruaVar.g && ruaVar.e()) {
                        ruaVar.c(a);
                        ruaVar.j();
                        break;
                    }
                }
                break;
            case 1:
                puaVar.b = null;
                puaVar.c = 0;
                if (puaVar.d != null) {
                    Utilities.d.a(puaVar.d);
                    puaVar.d = null;
                }
                rua ruaVar2 = puaVar.a;
                ruaVar2.i = null;
                ruaVar2.f = 0;
                ruaVar2.e = 0;
                if (!ruaVar2.g) {
                    ruaVar2.a();
                    break;
                }
                break;
            case 2:
                puaVar.d = null;
                rua ruaVar3 = puaVar.a;
                if (ruaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = puaVar.a("subscription_changed");
                    if (!ruaVar3.g && ruaVar3.e()) {
                        ruaVar3.c(a2);
                        ruaVar3.j();
                        break;
                    }
                }
                break;
            default:
                puaVar.a.i = puaVar.a("login");
                break;
        }
    }
}
