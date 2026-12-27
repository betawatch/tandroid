// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht6 b;

    public /* synthetic */ tr6(ht6 ht6Var, byte b) {
        this.a = b;
        this.b = ht6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ht6 ht6Var = this.b;
        switch (b) {
            case 0:
                ht6Var.R.m();
                break;
            case 1:
                ht6Var.S = null;
                ht6Var.T = null;
                ht6Var.o(true);
                ht6Var.e.m(null, null, ht6Var.f, null);
                al1 al1Var = ht6Var.n;
                qi9 qi9Var = ht6Var.O;
                al1Var.setAnimation(qi9Var);
                qi9Var.I(0);
                ht6Var.Q = true;
                break;
            case 2:
                ht6Var.Q = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = ht6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    an.J3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
