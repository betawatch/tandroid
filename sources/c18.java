// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o18 b;

    public /* synthetic */ c18(o18 o18Var, byte b) {
        this.a = b;
        this.b = o18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o18 o18Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = o18Var.r;
                if (!o18Var.Q && o18Var.isAttachedToWindow() && o18Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    hm.E3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(o18Var.b0, 0.0f);
                o18Var.T = ofFloat;
                ofFloat.addUpdateListener(new d18(o18Var, (byte) 0));
                ofFloat.addListener(new zb5(o18Var, (byte) 25));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(r53.h);
                ofFloat.start();
                break;
        }
    }
}
