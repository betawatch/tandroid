// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt6 b;

    public /* synthetic */ lt6(mt6 mt6Var, byte b) {
        this.a = b;
        this.b = mt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mt6 mt6Var = this.b;
        switch (b) {
            case 0:
                tj9 tj9Var = mt6Var.h;
                tj9Var.getAnimatedDrawable().J(0, false, false);
                tj9Var.d();
                EditTextBoldCursor editTextBoldCursor = mt6Var.b;
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                break;
            default:
                mt6Var.b.requestFocus();
                break;
        }
    }
}
