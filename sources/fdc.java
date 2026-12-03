// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fdc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pdc b;

    public /* synthetic */ fdc(pdc pdcVar, byte b) {
        this.a = b;
        this.b = pdcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        pdc pdcVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = pdcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        pdcVar.K0(true);
                        return;
                    }
                    pdcVar.g0[2].L(49);
                    pdcVar.g0[2].P(false, 0.0f);
                    pdcVar.a.d();
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = pdcVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                pdcVar.n.requestFocus();
                pl.G3(pdcVar.n);
                return;
            case 3:
                ej6 ej6Var = pdcVar.x;
                if (ej6Var == null || ej6Var.getVisibility() != 0) {
                    return;
                }
                pdcVar.x.f[0].requestFocus();
                return;
            case 4:
                if (pdcVar.h0 != null) {
                    pdcVar.K0(false);
                    return;
                }
                return;
            case 5:
                pdcVar.v0();
                return;
            case 6:
                pl.f3(new fdc(pdcVar, (byte) 7), 150L);
                return;
            default:
                fm2[] fm2VarArr = pdcVar.x.f;
                int length = fm2VarArr.length;
                while (i < length) {
                    fm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            fm2[] fm2VarArr2 = pdcVar.x.f;
            if (i >= fm2VarArr2.length) {
                return;
            }
            fm2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
