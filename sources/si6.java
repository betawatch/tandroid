// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk6 b;

    public /* synthetic */ si6(dk6 dk6Var, byte b) {
        this.a = b;
        this.b = dk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dk6 dk6Var = this.b;
        switch (b) {
            case 0:
                dk6Var.N.m();
                break;
            case 1:
                dk6Var.O = null;
                dk6Var.P = null;
                dk6Var.o(true);
                dk6Var.e.n(null, null, dk6Var.f, null);
                ej1 ej1Var = dk6Var.n;
                k79 k79Var = dk6Var.K;
                ej1Var.setAnimation(k79Var);
                k79Var.I(0);
                dk6Var.M = true;
                break;
            case 2:
                dk6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = dk6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    ol.F3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
