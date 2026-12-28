// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a88 b;

    public /* synthetic */ n78(a88 a88Var, byte b) {
        this.a = b;
        this.b = a88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = a88Var.r;
                if (!a88Var.T && a88Var.isAttachedToWindow() && a88Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    nm.J3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(a88Var.e0, 0.0f);
                a88Var.W = ofFloat;
                ofFloat.addUpdateListener(new o78(a88Var, (byte) 0));
                ofFloat.addListener(new gx7(a88Var, (byte) 5));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(h63.h);
                ofFloat.start();
                break;
        }
    }
}
