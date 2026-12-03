// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk6 b;

    public /* synthetic */ ui6(fk6 fk6Var, byte b) {
        this.a = b;
        this.b = fk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fk6 fk6Var = this.b;
        switch (b) {
            case 0:
                fk6Var.N.m();
                break;
            case 1:
                fk6Var.O = null;
                fk6Var.P = null;
                fk6Var.o(true);
                fk6Var.e.n(null, null, fk6Var.f, null);
                fj1 fj1Var = fk6Var.n;
                l79 l79Var = fk6Var.K;
                fj1Var.setAnimation(l79Var);
                l79Var.I(0);
                fk6Var.M = true;
                break;
            case 2:
                fk6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = fk6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    pl.G3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
