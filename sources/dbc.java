// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbc b;

    public /* synthetic */ dbc(nbc nbcVar, byte b) {
        this.a = b;
        this.b = nbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = nbcVar.n;
                if (editTextBoldCursor != null) {
                    if (editTextBoldCursor.length() == 0) {
                        nbcVar.J0(true);
                        return;
                    }
                    nbcVar.g0[2].K(49);
                    nbcVar.g0[2].O(false, 0.0f);
                    nbcVar.a.d();
                    return;
                }
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor2 = nbcVar.n;
                if (editTextBoldCursor2 == null || editTextBoldCursor2.getVisibility() != 0) {
                    return;
                }
                nbcVar.n.requestFocus();
                hl.F3(nbcVar.n);
                return;
            case 3:
                lh6 lh6Var = nbcVar.x;
                if (lh6Var == null || lh6Var.getVisibility() != 0) {
                    return;
                }
                nbcVar.x.f[0].requestFocus();
                return;
            case 4:
                if (nbcVar.h0 != null) {
                    nbcVar.J0(false);
                    return;
                }
                return;
            case 5:
                nbcVar.u0();
                return;
            case 6:
                hl.e3(new dbc(nbcVar, (byte) 7), 150L);
                return;
            default:
                yk2[] yk2VarArr = nbcVar.x.f;
                int length = yk2VarArr.length;
                while (i < length) {
                    yk2VarArr[i].A(0.0f);
                    i++;
                }
                return;
        }
        while (true) {
            yk2[] yk2VarArr2 = nbcVar.x.f;
            if (i >= yk2VarArr2.length) {
                return;
            }
            yk2VarArr2[i].A(0.0f);
            i++;
        }
    }
}
