// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn6 b;

    public /* synthetic */ ol6(bn6 bn6Var, byte b) {
        this.a = b;
        this.b = bn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bn6 bn6Var = this.b;
        switch (b) {
            case 0:
                bn6Var.R.m();
                break;
            case 1:
                bn6Var.S = null;
                bn6Var.T = null;
                bn6Var.o(true);
                bn6Var.e.m(null, null, bn6Var.f, null);
                qj1 qj1Var = bn6Var.n;
                pa9 pa9Var = bn6Var.O;
                qj1Var.setAnimation(pa9Var);
                pa9Var.I(0);
                bn6Var.Q = true;
                break;
            case 2:
                bn6Var.Q = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = bn6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    nm.J3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
