// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e48 b;

    public /* synthetic */ s38(e48 e48Var, byte b) {
        this.a = b;
        this.b = e48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e48 e48Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = e48Var.r;
                if (!e48Var.Q && e48Var.isAttachedToWindow() && e48Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    pl.G3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(e48Var.b0, 0.0f);
                e48Var.T = ofFloat;
                ofFloat.addUpdateListener(new t38(e48Var, (byte) 0));
                ofFloat.addListener(new be5((Object) e48Var, (byte) 25));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(k63.h);
                ofFloat.start();
                break;
        }
    }
}
