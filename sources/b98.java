// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n98 b;

    public /* synthetic */ b98(n98 n98Var, byte b) {
        this.a = b;
        this.b = n98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n98 n98Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = n98Var.r;
                if (!n98Var.Q && n98Var.isAttachedToWindow() && n98Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.I3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(n98Var.b0, 0.0f);
                n98Var.T = ofFloat;
                ofFloat.addUpdateListener(new c98(n98Var, (byte) 0));
                ofFloat.addListener(new t58(n98Var, (byte) 2));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(a73.h);
                ofFloat.start();
                break;
        }
    }
}
