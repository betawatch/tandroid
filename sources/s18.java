// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w18 b;
    public final /* synthetic */ rha c;

    public /* synthetic */ s18(w18 w18Var, rha rhaVar, byte b) {
        this.a = b;
        this.b = w18Var;
        this.c = rhaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rha rhaVar = this.c;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.c = rhaVar;
                RectF rectF = w18Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    w18Var.h = rectF;
                }
                w18Var.c.a(rectF);
                jc9 jc9Var = w18Var.a;
                if (jc9Var != null) {
                    jc9Var.f0();
                    break;
                }
                break;
            default:
                if (rhaVar != null && w18Var.q == 0) {
                    w18Var.q = dsb.b(w18Var.g);
                }
                byte b2 = 0;
                if (w18Var.H == (rhaVar != null)) {
                    if (rhaVar != w18Var.d) {
                        w18Var.d = rhaVar;
                        jc9 jc9Var2 = w18Var.a;
                        if (jc9Var2 != null) {
                            jc9Var2.f0();
                            break;
                        }
                    }
                } else {
                    w18Var.H = rhaVar != null;
                    ValueAnimator valueAnimator = w18Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        w18Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(w18Var.I, w18Var.H ? 1.0f : 0.0f);
                    w18Var.K = ofFloat;
                    ofFloat.addUpdateListener(new r18(w18Var, b2));
                    w18Var.K.addListener(new v18(w18Var, b2));
                    w18Var.K.setInterpolator(q53.h);
                    w18Var.K.start();
                    w18Var.d = rhaVar;
                    jc9 jc9Var3 = w18Var.a;
                    if (jc9Var3 != null) {
                        jc9Var3.f0();
                    }
                    if (w18Var.H) {
                        jx0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
