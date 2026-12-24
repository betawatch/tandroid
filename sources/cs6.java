// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt6 b;

    public /* synthetic */ cs6(qt6 qt6Var, byte b) {
        this.a = b;
        this.b = qt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qt6 qt6Var = this.b;
        switch (b) {
            case 0:
                qt6Var.R.m();
                break;
            case 1:
                qt6Var.S = null;
                qt6Var.T = null;
                qt6Var.o(true);
                qt6Var.e.m(null, null, qt6Var.f, null);
                hl1 hl1Var = qt6Var.n;
                vj9 vj9Var = qt6Var.O;
                hl1Var.setAnimation(vj9Var);
                vj9Var.I(0);
                qt6Var.Q = true;
                break;
            case 2:
                qt6Var.Q = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = qt6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    cn.I3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
