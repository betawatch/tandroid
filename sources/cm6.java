// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dm6 b;

    public /* synthetic */ cm6(dm6 dm6Var, byte b) {
        this.a = b;
        this.b = dm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dm6 dm6Var = this.b;
        switch (b) {
            case 0:
                la9 la9Var = dm6Var.h;
                la9Var.getAnimatedDrawable().J(0, false, false);
                la9Var.d();
                EditTextBoldCursor editTextBoldCursor = dm6Var.b;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            default:
                dm6Var.b.requestFocus();
                break;
        }
    }
}
