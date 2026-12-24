// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ ti8(p pVar, byte b) {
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
                cn.I3(pVar.f[0]);
                break;
            case 1:
                if (pVar.h0 != null) {
                    pVar.I0();
                    pVar.h0 = null;
                    break;
                }
                break;
            case 2:
                pVar.p0();
                break;
            default:
                pVar.getMessagesController().h4 = null;
                if (pVar.j1 == 3 && !pVar.isFinishing()) {
                    pVar.j1 = 4;
                    xj8 xj8Var = pVar.d1;
                    if (xj8Var != null) {
                        xj8Var.c(4);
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
