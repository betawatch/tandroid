// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm6 b;

    public /* synthetic */ bm6(cm6 cm6Var, byte b) {
        this.a = b;
        this.b = cm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cm6 cm6Var = this.b;
        switch (b) {
            case 0:
                ca9 ca9Var = cm6Var.h;
                ca9Var.getAnimatedDrawable().J(0, false, false);
                ca9Var.d();
                EditTextBoldCursor editTextBoldCursor = cm6Var.b;
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
                break;
            default:
                cm6Var.b.requestFocus();
                break;
        }
    }
}
