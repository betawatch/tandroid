// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class th8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ th8(p pVar, byte b) {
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
                    vi8 vi8Var = pVar.d1;
                    if (vi8Var != null) {
                        vi8Var.c(4);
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
