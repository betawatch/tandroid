// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
