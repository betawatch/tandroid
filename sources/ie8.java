// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve8 b;

    public /* synthetic */ ie8(ve8 ve8Var, byte b) {
        this.a = b;
        this.b = ve8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ve8 ve8Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = ve8Var.r;
                if (!ve8Var.T && ve8Var.isAttachedToWindow() && ve8Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    an.J3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ve8Var.e0, 0.0f);
                ve8Var.W = ofFloat;
                ofFloat.addUpdateListener(new je8(ve8Var, (byte) 0));
                ofFloat.addListener(new v48(ve8Var, (byte) 4));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(c93.h);
                ofFloat.start();
                break;
        }
    }
}
