// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj6 b;

    public /* synthetic */ mj6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                u69 u69Var = nj6Var.h;
                u69Var.getAnimatedDrawable().I(0, false, false);
                u69Var.d();
                EditTextBoldCursor editTextBoldCursor = nj6Var.b;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                break;
            default:
                nj6Var.b.requestFocus();
                break;
        }
    }
}
