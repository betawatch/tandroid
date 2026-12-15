// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thc b;

    public /* synthetic */ lhc(thc thcVar, byte b) {
        this.a = b;
        this.b = thcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        thc thcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = thcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        thcVar.G0(true);
                        return;
                    }
                    thcVar.c0[2].L(49);
                    thcVar.c0[2].P(false, 0.0f);
                    thcVar.a.d();
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = thcVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                thcVar.n.requestFocus();
                bm.H3(thcVar.n);
                return;
            case 2:
                vl6 vl6Var = thcVar.s;
                if (vl6Var == null || vl6Var.getVisibility() != 0) {
                    return;
                }
                thcVar.s.f[0].requestFocus();
                return;
            case 3:
                if (thcVar.d0 != null) {
                    thcVar.G0(false);
                    return;
                }
                return;
            case 4:
                thcVar.q0();
                return;
            case 5:
                bm.g3(new lhc(thcVar, (byte) 7), 150L);
                return;
            case 6:
                thcVar.J0();
                return;
            case 7:
                zm2[] zm2VarArr = thcVar.s.f;
                int length = zm2VarArr.length;
                while (i < length) {
                    zm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            zm2[] zm2VarArr2 = thcVar.s.f;
            if (i >= zm2VarArr2.length) {
                return;
            }
            zm2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
