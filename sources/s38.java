// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e48 b;

    public /* synthetic */ s38(e48 e48Var, byte b) {
        this.a = b;
        this.b = e48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e48 e48Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = e48Var.r;
                if (!e48Var.Q && e48Var.isAttachedToWindow() && e48Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    ol.F3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(e48Var.b0, 0.0f);
                e48Var.T = ofFloat;
                ofFloat.addUpdateListener(new t38(e48Var, (byte) 0));
                ofFloat.addListener(new ae5((Object) e48Var, (byte) 25));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
                break;
        }
    }
}
