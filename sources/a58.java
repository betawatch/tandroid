// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n58 b;

    public /* synthetic */ a58(n58 n58Var, byte b) {
        this.a = b;
        this.b = n58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n58 n58Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = n58Var.r;
                if (!n58Var.Q && n58Var.isAttachedToWindow() && n58Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    pl.G3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(n58Var.b0, 0.0f);
                n58Var.T = ofFloat;
                ofFloat.addUpdateListener(new b58(n58Var, (byte) 0));
                ofFloat.addListener(new sw4((Object) n58Var, (byte) 29));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
                break;
        }
    }
}
