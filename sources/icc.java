// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class icc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scc b;

    public /* synthetic */ icc(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = sccVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        sccVar.J0(true);
                        return;
                    }
                    sccVar.g0[2].K(49);
                    sccVar.g0[2].O(false, 0.0f);
                    sccVar.a.d();
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = sccVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                sccVar.n.requestFocus();
                gl.F3(sccVar.n);
                return;
            case 3:
                ji6 ji6Var = sccVar.x;
                if (ji6Var == null || ji6Var.getVisibility() != 0) {
                    return;
                }
                sccVar.x.f[0].requestFocus();
                return;
            case 4:
                if (sccVar.h0 != null) {
                    sccVar.J0(false);
                    return;
                }
                return;
            case 5:
                sccVar.u0();
                return;
            case 6:
                gl.e3(new icc(sccVar, (byte) 7), 150L);
                return;
            default:
                rl2[] rl2VarArr = sccVar.x.f;
                int length = rl2VarArr.length;
                while (i < length) {
                    rl2VarArr[i].A(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            rl2[] rl2VarArr2 = sccVar.x.f;
            if (i >= rl2VarArr2.length) {
                return;
            }
            rl2VarArr2[i].A(0.0f);
            i++;
        }
    }
}
