// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm6 b;

    public /* synthetic */ ll6(xm6 xm6Var, byte b) {
        this.a = b;
        this.b = xm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xm6 xm6Var = this.b;
        switch (b) {
            case 0:
                xm6Var.N.m();
                break;
            case 1:
                xm6Var.O = null;
                xm6Var.P = null;
                xm6Var.o(true);
                xm6Var.e.n(null, null, xm6Var.f, null);
                oj1 oj1Var = xm6Var.n;
                db9 db9Var = xm6Var.K;
                oj1Var.setAnimation(db9Var);
                db9Var.I(0);
                xm6Var.M = true;
                break;
            case 2:
                xm6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = xm6Var.c;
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
