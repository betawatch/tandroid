// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ di6 b;

    public /* synthetic */ rg6(di6 di6Var, byte b) {
        this.a = b;
        this.b = di6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        di6 di6Var = this.b;
        switch (b) {
            case 0:
                di6Var.N.m();
                break;
            case 1:
                di6Var.O = null;
                di6Var.P = null;
                di6Var.o(true);
                di6Var.e.n(null, null, di6Var.f, null);
                dj1 dj1Var = di6Var.n;
                q49 q49Var = di6Var.K;
                dj1Var.setAnimation(q49Var);
                q49Var.H(0);
                di6Var.M = true;
                break;
            case 2:
                di6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = di6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    hm.E3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
