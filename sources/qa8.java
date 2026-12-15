// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ qa8(p pVar, byte b) {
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
                bm.H3(pVar.f[0]);
                break;
            case 1:
                if (pVar.e0 != null) {
                    pVar.B0();
                    pVar.e0 = null;
                    break;
                }
                break;
            case 2:
                pVar.j0();
                break;
            default:
                pVar.getMessagesController().e4 = null;
                if (pVar.g1 == 3 && !pVar.isFinishing()) {
                    pVar.g1 = 4;
                    tb8 tb8Var = pVar.a1;
                    if (tb8Var != null) {
                        tb8Var.c(4);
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
