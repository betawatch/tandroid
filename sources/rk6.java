// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk6 b;

    public /* synthetic */ rk6(sk6 sk6Var, byte b) {
        this.a = b;
        this.b = sk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sk6 sk6Var = this.b;
        switch (b) {
            case 0:
                x89 x89Var = sk6Var.h;
                x89Var.getAnimatedDrawable().J(0, false, false);
                x89Var.d();
                EditTextBoldCursor editTextBoldCursor = sk6Var.b;
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                break;
            default:
                sk6Var.b.requestFocus();
                break;
        }
    }
}
