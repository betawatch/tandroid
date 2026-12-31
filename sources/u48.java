// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class u48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g58 b;

    public /* synthetic */ u48(g58 g58Var, byte b) {
        this.a = b;
        this.b = g58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g58 g58Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = g58Var.r;
                if (!g58Var.T && g58Var.isAttachedToWindow() && g58Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    pm.J3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(g58Var.e0, 0.0f);
                g58Var.W = ofFloat;
                ofFloat.addUpdateListener(new v48(g58Var, (byte) 0));
                ofFloat.addListener(new eu7(g58Var, (byte) 5));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(t43.h);
                ofFloat.start();
                break;
        }
    }
}
