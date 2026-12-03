// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class edc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ odc b;

    public /* synthetic */ edc(odc odcVar, byte b) {
        this.a = b;
        this.b = odcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        odc odcVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = odcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        odcVar.K0(true);
                        return;
                    }
                    odcVar.g0[2].L(49);
                    odcVar.g0[2].P(false, 0.0f);
                    odcVar.a.d();
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = odcVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                odcVar.n.requestFocus();
                ol.F3(odcVar.n);
                return;
            case 3:
                cj6 cj6Var = odcVar.x;
                if (cj6Var == null || cj6Var.getVisibility() != 0) {
                    return;
                }
                odcVar.x.f[0].requestFocus();
                return;
            case 4:
                if (odcVar.h0 != null) {
                    odcVar.K0(false);
                    return;
                }
                return;
            case 5:
                odcVar.v0();
                return;
            case 6:
                ol.e3(new edc(odcVar, (byte) 7), 150L);
                return;
            default:
                em2[] em2VarArr = odcVar.x.f;
                int length = em2VarArr.length;
                while (i < length) {
                    em2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            em2[] em2VarArr2 = odcVar.x.f;
            if (i >= em2VarArr2.length) {
                return;
            }
            em2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
