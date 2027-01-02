// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi6 b;

    public /* synthetic */ ei6(gi6 gi6Var, byte b) {
        this.a = b;
        this.b = gi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gi6 gi6Var = this.b;
        switch (b) {
            case 0:
                p39 p39Var = gi6Var.h;
                p39Var.getAnimatedDrawable().J(0, false, false);
                p39Var.d();
                EditTextBoldCursor editTextBoldCursor = gi6Var.b;
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                break;
            default:
                gi6Var.b.requestFocus();
                break;
        }
    }
}
