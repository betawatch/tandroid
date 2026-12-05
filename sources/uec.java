// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ efc b;

    public /* synthetic */ uec(efc efcVar, byte b) {
        this.a = b;
        this.b = efcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        efc efcVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = efcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        efcVar.K0(true);
                        return;
                    }
                    efcVar.g0[2].L(49);
                    efcVar.g0[2].P(false, 0.0f);
                    efcVar.a.d();
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = efcVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                efcVar.n.requestFocus();
                pl.G3(efcVar.n);
                return;
            case 3:
                oj6 oj6Var = efcVar.x;
                if (oj6Var == null || oj6Var.getVisibility() != 0) {
                    return;
                }
                efcVar.x.f[0].requestFocus();
                return;
            case 4:
                if (efcVar.h0 != null) {
                    efcVar.K0(false);
                    return;
                }
                return;
            case 5:
                efcVar.v0();
                return;
            case 6:
                pl.f3(new uec(efcVar, (byte) 7), 150L);
                return;
            default:
                em2[] em2VarArr = efcVar.x.f;
                int length = em2VarArr.length;
                while (i < length) {
                    em2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            em2[] em2VarArr2 = efcVar.x.f;
            if (i >= em2VarArr2.length) {
                return;
            }
            em2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
