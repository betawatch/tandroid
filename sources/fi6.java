// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi6 b;

    public /* synthetic */ fi6(gi6 gi6Var, byte b) {
        this.a = b;
        this.b = gi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gi6 gi6Var = this.b;
        switch (b) {
            case 0:
                t49 t49Var = gi6Var.h;
                t49Var.getAnimatedDrawable().I(0, false, false);
                t49Var.d();
                EditTextBoldCursor editTextBoldCursor = gi6Var.b;
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
                break;
            default:
                gi6Var.b.requestFocus();
                break;
        }
    }
}
