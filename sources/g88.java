// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ g88(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.f[0].requestFocus();
                pl.G3(pVar.f[0]);
                break;
            case 1:
                if (pVar.e0 != null) {
                    pVar.A0();
                    pVar.e0 = null;
                    break;
                }
                break;
            case 2:
                pVar.i0();
                break;
            default:
                pVar.getMessagesController().e4 = null;
                if (pVar.g1 == 3 && !pVar.isFinishing()) {
                    pVar.g1 = 4;
                    i98 i98Var = pVar.a1;
                    if (i98Var != null) {
                        i98Var.c(4);
                    }
                    pVar.finishFragment();
                    break;
                } else if (pVar.g1 == 1 && !pVar.isFinishing()) {
                    pVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
