// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ oi8(p pVar, byte b) {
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
                an.J3(pVar.f[0]);
                break;
            case 1:
                if (pVar.h0 != null) {
                    pVar.I0();
                    pVar.h0 = null;
                    break;
                }
                break;
            case 2:
                pVar.q0();
                break;
            default:
                pVar.getMessagesController().h4 = null;
                if (pVar.j1 == 3 && !pVar.isFinishing()) {
                    pVar.j1 = 4;
                    sj8 sj8Var = pVar.d1;
                    if (sj8Var != null) {
                        sj8Var.c(4);
                    }
                    pVar.finishFragment();
                    break;
                } else if (pVar.j1 == 1 && !pVar.isFinishing()) {
                    pVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
