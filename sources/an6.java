// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn6 b;

    public /* synthetic */ an6(bn6 bn6Var, byte b) {
        this.a = b;
        this.b = bn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bn6 bn6Var = this.b;
        switch (b) {
            case 0:
                hb9 hb9Var = bn6Var.h;
                hb9Var.getAnimatedDrawable().J(0, false, false);
                hb9Var.d();
                EditTextBoldCursor editTextBoldCursor = bn6Var.b;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            default:
                bn6Var.b.requestFocus();
                break;
        }
    }
}
