// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is6 b;

    public /* synthetic */ hs6(is6 is6Var, byte b) {
        this.a = b;
        this.b = is6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        is6 is6Var = this.b;
        switch (b) {
            case 0:
                ei9 ei9Var = is6Var.h;
                ei9Var.getAnimatedDrawable().J(0, false, false);
                ei9Var.d();
                EditTextBoldCursor editTextBoldCursor = is6Var.b;
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                break;
            default:
                is6Var.b.requestFocus();
                break;
        }
    }
}
