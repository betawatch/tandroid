// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk6 b;

    public /* synthetic */ ej6(pk6 pk6Var, byte b) {
        this.a = b;
        this.b = pk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pk6 pk6Var = this.b;
        switch (b) {
            case 0:
                pk6Var.N.m();
                break;
            case 1:
                pk6Var.O = null;
                pk6Var.P = null;
                pk6Var.o(true);
                pk6Var.e.n(null, null, pk6Var.f, null);
                ej1 ej1Var = pk6Var.n;
                u89 u89Var = pk6Var.K;
                ej1Var.setAnimation(u89Var);
                u89Var.I(0);
                pk6Var.M = true;
                break;
            case 2:
                pk6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = pk6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    pl.G3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
