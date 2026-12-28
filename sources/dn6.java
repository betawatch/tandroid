// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en6 b;

    public /* synthetic */ dn6(en6 en6Var, byte b) {
        this.a = b;
        this.b = en6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        en6 en6Var = this.b;
        switch (b) {
            case 0:
                sa9 sa9Var = en6Var.h;
                sa9Var.getAnimatedDrawable().J(0, false, false);
                sa9Var.d();
                EditTextBoldCursor editTextBoldCursor = en6Var.b;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                break;
            default:
                en6Var.b.requestFocus();
                break;
        }
    }
}
