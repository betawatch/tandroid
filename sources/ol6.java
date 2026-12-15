// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an6 b;

    public /* synthetic */ ol6(an6 an6Var, byte b) {
        this.a = b;
        this.b = an6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        an6 an6Var = this.b;
        switch (b) {
            case 0:
                an6Var.N.m();
                break;
            case 1:
                an6Var.O = null;
                an6Var.P = null;
                an6Var.o(true);
                an6Var.e.n(null, null, an6Var.f, null);
                oj1 oj1Var = an6Var.n;
                gb9 gb9Var = an6Var.K;
                oj1Var.setAnimation(gb9Var);
                gb9Var.I(0);
                an6Var.M = true;
                break;
            case 2:
                an6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = an6Var.c;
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
