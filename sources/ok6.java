// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am6 b;

    public /* synthetic */ ok6(am6 am6Var, byte b) {
        this.a = b;
        this.b = am6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        am6 am6Var = this.b;
        switch (b) {
            case 0:
                am6Var.N.m();
                break;
            case 1:
                am6Var.O = null;
                am6Var.P = null;
                am6Var.o(true);
                am6Var.e.n(null, null, am6Var.f, null);
                oj1 oj1Var = am6Var.n;
                ia9 ia9Var = am6Var.K;
                oj1Var.setAnimation(ia9Var);
                ia9Var.I(0);
                am6Var.M = true;
                break;
            case 2:
                am6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = am6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
