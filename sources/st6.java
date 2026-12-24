// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tt6 b;

    public /* synthetic */ st6(tt6 tt6Var, byte b) {
        this.a = b;
        this.b = tt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tt6 tt6Var = this.b;
        switch (b) {
            case 0:
                yj9 yj9Var = tt6Var.h;
                yj9Var.getAnimatedDrawable().J(0, false, false);
                yj9Var.d();
                EditTextBoldCursor editTextBoldCursor = tt6Var.b;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                break;
            default:
                tt6Var.b.requestFocus();
                break;
        }
    }
}
