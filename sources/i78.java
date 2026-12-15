// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u78 b;

    public /* synthetic */ i78(u78 u78Var, byte b) {
        this.a = b;
        this.b = u78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u78 u78Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = u78Var.r;
                if (!u78Var.Q && u78Var.isAttachedToWindow() && u78Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(u78Var.b0, 0.0f);
                u78Var.T = ofFloat;
                ofFloat.addUpdateListener(new j78(u78Var, (byte) 0));
                ofFloat.addListener(new c48(u78Var, (byte) 2));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
                break;
        }
    }
}
