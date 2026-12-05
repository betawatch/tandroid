// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u38 b;
    public final /* synthetic */ oja c;

    public /* synthetic */ p38(u38 u38Var, oja ojaVar, byte b) {
        this.a = b;
        this.b = u38Var;
        this.c = ojaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oja ojaVar = this.c;
        u38 u38Var = this.b;
        switch (b) {
            case 0:
                u38Var.c = ojaVar;
                RectF rectF = u38Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    u38Var.h = rectF;
                }
                u38Var.c.a(rectF);
                vp8 vp8Var = u38Var.a;
                if (vp8Var != null) {
                    vp8Var.c0();
                    break;
                }
                break;
            default:
                if (ojaVar != null && u38Var.q == 0) {
                    u38Var.q = jub.b(u38Var.g);
                }
                byte b2 = 0;
                if (u38Var.H == (ojaVar != null)) {
                    if (ojaVar != u38Var.d) {
                        u38Var.d = ojaVar;
                        vp8 vp8Var2 = u38Var.a;
                        if (vp8Var2 != null) {
                            vp8Var2.c0();
                            break;
                        }
                    }
                } else {
                    u38Var.H = ojaVar != null;
                    ValueAnimator valueAnimator = u38Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        u38Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(u38Var.I, u38Var.H ? 1.0f : 0.0f);
                    u38Var.K = ofFloat;
                    ofFloat.addUpdateListener(new o38(u38Var, b2));
                    u38Var.K.addListener(new t38(u38Var, b2));
                    u38Var.K.setInterpolator(j63.h);
                    u38Var.K.start();
                    u38Var.d = ojaVar;
                    vp8 vp8Var3 = u38Var.a;
                    if (vp8Var3 != null) {
                        vp8Var3.c0();
                    }
                    if (u38Var.H) {
                        wx0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
