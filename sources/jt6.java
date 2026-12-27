// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt6 b;

    public /* synthetic */ jt6(kt6 kt6Var, byte b) {
        this.a = b;
        this.b = kt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kt6 kt6Var = this.b;
        switch (b) {
            case 0:
                ti9 ti9Var = kt6Var.h;
                ti9Var.getAnimatedDrawable().J(0, false, false);
                ti9Var.d();
                EditTextBoldCursor editTextBoldCursor = kt6Var.b;
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
                break;
            default:
                kt6Var.b.requestFocus();
                break;
        }
    }
}
