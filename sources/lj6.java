// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj6 b;

    public /* synthetic */ lj6(mj6 mj6Var, byte b) {
        this.a = b;
        this.b = mj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mj6 mj6Var = this.b;
        switch (b) {
            case 0:
                w69 w69Var = mj6Var.h;
                w69Var.getAnimatedDrawable().I(0, false, false);
                w69Var.d();
                EditTextBoldCursor editTextBoldCursor = mj6Var.b;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                break;
            default:
                mj6Var.b.requestFocus();
                break;
        }
    }
}
