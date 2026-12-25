// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ af8 b;

    public /* synthetic */ ne8(af8 af8Var, byte b) {
        this.a = b;
        this.b = af8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        af8 af8Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = af8Var.r;
                if (!af8Var.T && af8Var.isAttachedToWindow() && af8Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    cn.I3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(af8Var.e0, 0.0f);
                af8Var.W = ofFloat;
                ofFloat.addUpdateListener(new oe8(af8Var, (byte) 0));
                ofFloat.addListener(new a58(af8Var, (byte) 4));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(k93.h);
                ofFloat.start();
                break;
        }
    }
}
