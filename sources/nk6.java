// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl6 b;

    public /* synthetic */ nk6(zl6 zl6Var, byte b) {
        this.a = b;
        this.b = zl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zl6 zl6Var = this.b;
        switch (b) {
            case 0:
                zl6Var.N.m();
                break;
            case 1:
                zl6Var.O = null;
                zl6Var.P = null;
                zl6Var.o(true);
                zl6Var.e.n(null, null, zl6Var.f, null);
                lj1 lj1Var = zl6Var.n;
                z99 z99Var = zl6Var.K;
                lj1Var.setAnimation(z99Var);
                z99Var.I(0);
                zl6Var.M = true;
                break;
            case 2:
                zl6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = zl6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    am.H3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
