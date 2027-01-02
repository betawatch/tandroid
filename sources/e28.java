// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q28 b;

    public /* synthetic */ e28(q28 q28Var, byte b) {
        this.a = b;
        this.b = q28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q28 q28Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = q28Var.r;
                if (!q28Var.T && q28Var.isAttachedToWindow() && q28Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    pm.J3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(q28Var.e0, 0.0f);
                q28Var.W = ofFloat;
                ofFloat.addUpdateListener(new f28(q28Var, (byte) 0));
                ofFloat.addListener(new rr7(q28Var, (byte) 5));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(q33.h);
                ofFloat.start();
                break;
        }
    }
}
