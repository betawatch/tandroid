// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class si6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk6 b;

    public /* synthetic */ si6(gk6 gk6Var, byte b) {
        this.a = b;
        this.b = gk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gk6 gk6Var = this.b;
        switch (b) {
            case 0:
                gk6Var.R.m();
                break;
            case 1:
                gk6Var.S = null;
                gk6Var.T = null;
                gk6Var.o(true);
                gk6Var.e.n(null, null, gk6Var.f, null);
                aj1 aj1Var = gk6Var.n;
                a79 a79Var = gk6Var.O;
                aj1Var.setAnimation(a79Var);
                a79Var.I(0);
                gk6Var.Q = true;
                break;
            case 2:
                gk6Var.Q = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = gk6Var.c;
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
