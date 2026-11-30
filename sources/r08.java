// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e18 b;

    public /* synthetic */ r08(e18 e18Var, byte b) {
        this.a = b;
        this.b = e18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e18 e18Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = e18Var.r;
                if (!e18Var.Q && e18Var.isAttachedToWindow() && e18Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    gl.F3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(e18Var.b0, 0.0f);
                e18Var.T = ofFloat;
                ofFloat.addUpdateListener(new s08(e18Var, (byte) 0));
                ofFloat.addListener(new yd5((Object) e18Var, (byte) 23));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(t43.h);
                ofFloat.start();
                break;
        }
    }
}
