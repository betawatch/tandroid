// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class lta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ota b;

    public /* synthetic */ lta(ota otaVar, byte b) {
        this.a = b;
        this.b = otaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ota otaVar = this.b;
        switch (b) {
            case 0:
                qta qtaVar = otaVar.a;
                if (qtaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = otaVar.a("background");
                    if (!qtaVar.g && qtaVar.e()) {
                        qtaVar.c(a);
                        qtaVar.j();
                        break;
                    }
                }
                break;
            case 1:
                otaVar.b = null;
                otaVar.c = 0;
                if (otaVar.d != null) {
                    Utilities.d.a(otaVar.d);
                    otaVar.d = null;
                }
                qta qtaVar2 = otaVar.a;
                qtaVar2.i = null;
                qtaVar2.f = 0;
                qtaVar2.e = 0;
                if (!qtaVar2.g) {
                    qtaVar2.a();
                    break;
                }
                break;
            case 2:
                otaVar.d = null;
                qta qtaVar3 = otaVar.a;
                if (qtaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = otaVar.a("subscription_changed");
                    if (!qtaVar3.g && qtaVar3.e()) {
                        qtaVar3.c(a2);
                        qtaVar3.j();
                        break;
                    }
                }
                break;
            default:
                otaVar.a.i = otaVar.a("login");
                break;
        }
    }
}
