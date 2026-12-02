// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek6 b;

    public /* synthetic */ ti6(ek6 ek6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ek6Var.N.m();
                break;
            case 1:
                ek6Var.O = null;
                ek6Var.P = null;
                ek6Var.o(true);
                ek6Var.e.n(null, null, ek6Var.f, null);
                ej1 ej1Var = ek6Var.n;
                l79 l79Var = ek6Var.K;
                ej1Var.setAnimation(l79Var);
                l79Var.H(0);
                ek6Var.M = true;
                break;
            case 2:
                ek6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = ek6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    ol.F3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
