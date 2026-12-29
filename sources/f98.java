// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class f98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r98 b;

    public /* synthetic */ f98(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = r98Var.r;
                if (!r98Var.T && r98Var.isAttachedToWindow() && r98Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    nm.J3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(r98Var.e0, 0.0f);
                r98Var.W = ofFloat;
                ofFloat.addUpdateListener(new g98(r98Var, (byte) 0));
                ofFloat.addListener(new my7(r98Var, (byte) 5));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(i63.h);
                ofFloat.start();
                break;
        }
    }
}
