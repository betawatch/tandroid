// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi6 b;

    public /* synthetic */ ng6(bi6 bi6Var, byte b) {
        this.a = b;
        this.b = bi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bi6 bi6Var = this.b;
        switch (b) {
            case 0:
                bi6Var.R.m();
                break;
            case 1:
                bi6Var.S = null;
                bi6Var.T = null;
                bi6Var.o(true);
                bi6Var.e.m(null, null, bi6Var.f, null);
                ti1 ti1Var = bi6Var.n;
                n39 n39Var = bi6Var.O;
                ti1Var.setAnimation(n39Var);
                n39Var.I(0);
                bi6Var.Q = true;
                break;
            case 2:
                bi6Var.Q = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = bi6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    pm.J3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
