// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;

    public /* synthetic */ jh6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                m49 m49Var = kh6Var.h;
                m49Var.getAnimatedDrawable().I(0, false, false);
                m49Var.d();
                EditTextBoldCursor editTextBoldCursor = kh6Var.b;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                break;
            default:
                kh6Var.b.requestFocus();
                break;
        }
    }
}
