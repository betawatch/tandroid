// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b78 b;

    public /* synthetic */ o68(b78 b78Var, byte b) {
        this.a = b;
        this.b = b78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b78 b78Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = b78Var.r;
                if (!b78Var.Q && b78Var.isAttachedToWindow() && b78Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(b78Var.b0, 0.0f);
                b78Var.T = ofFloat;
                ofFloat.addUpdateListener(new q68(b78Var, (byte) 0));
                ofFloat.addListener(new v48(b78Var, (byte) 1));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(t63.h);
                ofFloat.start();
                break;
        }
    }
}
