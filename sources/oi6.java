// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi6 b;

    public /* synthetic */ oi6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                s59 s59Var = pi6Var.h;
                s59Var.getAnimatedDrawable().I(0, false, false);
                s59Var.d();
                EditTextBoldCursor editTextBoldCursor = pi6Var.b;
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
                break;
            default:
                pi6Var.b.requestFocus();
                break;
        }
    }
}
