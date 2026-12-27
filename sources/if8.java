// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class if8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf8 b;

    public /* synthetic */ if8(vf8 vf8Var, byte b) {
        this.a = b;
        this.b = vf8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vf8 vf8Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = vf8Var.r;
                if (!vf8Var.T && vf8Var.isAttachedToWindow() && vf8Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    an.J3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(vf8Var.e0, 0.0f);
                vf8Var.W = ofFloat;
                ofFloat.addUpdateListener(new jf8(vf8Var, (byte) 0));
                ofFloat.addListener(new j58(vf8Var, (byte) 4));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(d93.h);
                ofFloat.start();
                break;
        }
    }
}
