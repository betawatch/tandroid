// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lfc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfc b;

    public /* synthetic */ lfc(tfc tfcVar, byte b) {
        this.a = b;
        this.b = tfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        tfc tfcVar = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = tfcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        tfcVar.G0(true);
                        return;
                    }
                    tfcVar.c0[2].L(49);
                    tfcVar.c0[2].P(false, 0.0f);
                    tfcVar.a.d();
                    return;
                }
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor2 = tfcVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                tfcVar.n.requestFocus();
                am.H3(tfcVar.n);
                return;
            case 2:
                xk6 xk6Var = tfcVar.s;
                if (xk6Var == null || xk6Var.getVisibility() != 0) {
                    return;
                }
                tfcVar.s.f[0].requestFocus();
                return;
            case 3:
                if (tfcVar.d0 != null) {
                    tfcVar.G0(false);
                    return;
                }
                return;
            case 4:
                tfcVar.q0();
                return;
            case 5:
                am.g3(new lfc(tfcVar, (byte) 7), 150L);
                return;
            case 6:
                tfcVar.J0();
                return;
            case 7:
                nm2[] nm2VarArr = tfcVar.s.f;
                int length = nm2VarArr.length;
                while (i < length) {
                    nm2VarArr[i].B(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            nm2[] nm2VarArr2 = tfcVar.s.f;
            if (i >= nm2VarArr2.length) {
                return;
            }
            nm2VarArr2[i].B(0.0f);
            i++;
        }
    }
}
