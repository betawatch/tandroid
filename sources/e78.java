// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q78 b;

    public /* synthetic */ e78(q78 q78Var, byte b) {
        this.a = b;
        this.b = q78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = q78Var.r;
                if (!q78Var.Q && q78Var.isAttachedToWindow() && q78Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(q78Var.b0, 0.0f);
                q78Var.T = ofFloat;
                ofFloat.addUpdateListener(new f78(q78Var, (byte) 0));
                ofFloat.addListener(new x38(q78Var, (byte) 2));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
                break;
        }
    }
}
