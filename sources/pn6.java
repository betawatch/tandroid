// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qn6 b;

    public /* synthetic */ pn6(qn6 qn6Var, byte b) {
        this.a = b;
        this.b = qn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qn6 qn6Var = this.b;
        switch (b) {
            case 0:
                fd9 fd9Var = qn6Var.h;
                fd9Var.getAnimatedDrawable().J(0, false, false);
                fd9Var.d();
                EditTextBoldCursor editTextBoldCursor = qn6Var.b;
                editTextBoldCursor.requestFocus();
                bm.I3(editTextBoldCursor);
                break;
            default:
                qn6Var.b.requestFocus();
                break;
        }
    }
}
