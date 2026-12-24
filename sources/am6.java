// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class am6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn6 b;

    public /* synthetic */ am6(nn6 nn6Var, byte b) {
        this.a = b;
        this.b = nn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                nn6Var.O.m();
                break;
            case 1:
                nn6Var.P = null;
                nn6Var.Q = null;
                nn6Var.o(true);
                nn6Var.e.n(null, null, nn6Var.f, null);
                lj1 lj1Var = nn6Var.n;
                cd9 cd9Var = nn6Var.L;
                lj1Var.setAnimation(cd9Var);
                cd9Var.I(0);
                nn6Var.N = true;
                break;
            case 2:
                nn6Var.N = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = nn6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.I3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
