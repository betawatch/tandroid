// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym6 b;

    public /* synthetic */ ml6(ym6 ym6Var, byte b) {
        this.a = b;
        this.b = ym6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym6 ym6Var = this.b;
        switch (b) {
            case 0:
                ym6Var.N.m();
                break;
            case 1:
                ym6Var.O = null;
                ym6Var.P = null;
                ym6Var.o(true);
                ym6Var.e.n(null, null, ym6Var.f, null);
                oj1 oj1Var = ym6Var.n;
                eb9 eb9Var = ym6Var.K;
                oj1Var.setAnimation(eb9Var);
                eb9Var.I(0);
                ym6Var.M = true;
                break;
            case 2:
                ym6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = ym6Var.c;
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
