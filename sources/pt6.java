// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt6 b;

    public /* synthetic */ pt6(qt6 qt6Var, byte b) {
        this.a = b;
        this.b = qt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qt6 qt6Var = this.b;
        switch (b) {
            case 0:
                yi9 yi9Var = qt6Var.h;
                yi9Var.getAnimatedDrawable().J(0, false, false);
                yi9Var.d();
                EditTextBoldCursor editTextBoldCursor = qt6Var.b;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                break;
            default:
                qt6Var.b.requestFocus();
                break;
        }
    }
}
