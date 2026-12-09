// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i58 b;
    public final /* synthetic */ uka c;

    public /* synthetic */ e58(i58 i58Var, uka ukaVar, byte b) {
        this.a = b;
        this.b = i58Var;
        this.c = ukaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uka ukaVar = this.c;
        i58 i58Var = this.b;
        switch (b) {
            case 0:
                i58Var.c = ukaVar;
                RectF rectF = i58Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    i58Var.h = rectF;
                }
                i58Var.c.a(rectF);
                tm4 tm4Var = i58Var.a;
                if (tm4Var != null) {
                    tm4Var.O();
                    break;
                }
                break;
            default:
                if (ukaVar != null && i58Var.q == 0) {
                    i58Var.q = mvb.b(i58Var.g);
                }
                byte b2 = 0;
                if (i58Var.H == (ukaVar != null)) {
                    if (ukaVar != i58Var.d) {
                        i58Var.d = ukaVar;
                        tm4 tm4Var2 = i58Var.a;
                        if (tm4Var2 != null) {
                            tm4Var2.O();
                            break;
                        }
                    }
                } else {
                    i58Var.H = ukaVar != null;
                    ValueAnimator valueAnimator = i58Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        i58Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(i58Var.I, i58Var.H ? 1.0f : 0.0f);
                    i58Var.K = ofFloat;
                    ofFloat.addUpdateListener(new d58(i58Var, b2));
                    i58Var.K.addListener(new h58(i58Var, b2));
                    i58Var.K.setInterpolator(t63.h);
                    i58Var.K.start();
                    i58Var.d = ukaVar;
                    tm4 tm4Var3 = i58Var.a;
                    if (tm4Var3 != null) {
                        tm4Var3.O();
                    }
                    if (i58Var.H) {
                        gy0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
