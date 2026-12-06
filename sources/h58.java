// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class h58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v58 b;

    public /* synthetic */ h58(v58 v58Var, byte b) {
        this.a = b;
        this.b = v58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v58 v58Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = v58Var.r;
                if (!v58Var.Q && v58Var.isAttachedToWindow() && v58Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    ul.G3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(v58Var.b0, 0.0f);
                v58Var.T = ofFloat;
                ofFloat.addUpdateListener(new i58(v58Var, (byte) 0));
                ofFloat.addListener(new xw4((Object) v58Var, (byte) 29));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(n63.h);
                ofFloat.start();
                break;
        }
    }
}
