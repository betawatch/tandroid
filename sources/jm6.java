// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn6 b;

    public /* synthetic */ jm6(xn6 xn6Var, byte b) {
        this.a = b;
        this.b = xn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xn6 xn6Var = this.b;
        switch (b) {
            case 0:
                xn6Var.R.m();
                break;
            case 1:
                xn6Var.S = null;
                xn6Var.T = null;
                xn6Var.o(true);
                xn6Var.e.m(null, null, xn6Var.f, null);
                rj1 rj1Var = xn6Var.n;
                ic9 ic9Var = xn6Var.O;
                rj1Var.setAnimation(ic9Var);
                ic9Var.I(0);
                xn6Var.Q = true;
                break;
            case 2:
                xn6Var.Q = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = xn6Var.c;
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
