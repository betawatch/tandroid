// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk6 b;

    public /* synthetic */ fk6(gk6 gk6Var, byte b) {
        this.a = b;
        this.b = gk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gk6 gk6Var = this.b;
        switch (b) {
            case 0:
                n79 n79Var = gk6Var.h;
                n79Var.getAnimatedDrawable().J(0, false, false);
                n79Var.d();
                EditTextBoldCursor editTextBoldCursor = gk6Var.b;
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                break;
            default:
                gk6Var.b.requestFocus();
                break;
        }
    }
}
