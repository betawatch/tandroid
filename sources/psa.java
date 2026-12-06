// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class psa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rsa b;

    public /* synthetic */ psa(rsa rsaVar, byte b) {
        this.a = b;
        this.b = rsaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                tsa tsaVar = rsaVar.a;
                if (tsaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = rsaVar.a("background");
                    if (!tsaVar.g && tsaVar.e()) {
                        tsaVar.c(a);
                        tsaVar.j();
                        break;
                    }
                }
                break;
            case 1:
                rsaVar.b = null;
                rsaVar.c = 0;
                if (rsaVar.d != null) {
                    Utilities.d.a(rsaVar.d);
                    rsaVar.d = null;
                }
                tsa tsaVar2 = rsaVar.a;
                tsaVar2.i = null;
                tsaVar2.f = 0;
                tsaVar2.e = 0;
                if (!tsaVar2.g) {
                    tsaVar2.a();
                    break;
                }
                break;
            case 2:
                rsaVar.d = null;
                tsa tsaVar3 = rsaVar.a;
                if (tsaVar3.e()) {
                    TL_account.inputSimBindDiagnosticEvent a2 = rsaVar.a("subscription_changed");
                    if (!tsaVar3.g && tsaVar3.e()) {
                        tsaVar3.c(a2);
                        tsaVar3.j();
                        break;
                    }
                }
                break;
            default:
                rsaVar.a.i = rsaVar.a("login");
                break;
        }
    }
}
