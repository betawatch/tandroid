// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d48 b;

    public /* synthetic */ r38(d48 d48Var, byte b) {
        this.a = b;
        this.b = d48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d48 d48Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = d48Var.r;
                if (!d48Var.Q && d48Var.isAttachedToWindow() && d48Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    ol.F3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(d48Var.b0, 0.0f);
                d48Var.T = ofFloat;
                ofFloat.addUpdateListener(new s38(d48Var, (byte) 0));
                ofFloat.addListener(new zd5((Object) d48Var, (byte) 25));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
                break;
        }
    }
}
