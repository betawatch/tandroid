// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r08 b;
    public final /* synthetic */ mga c;

    public /* synthetic */ n08(r08 r08Var, mga mgaVar, byte b) {
        this.a = b;
        this.b = r08Var;
        this.c = mgaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mga mgaVar = this.c;
        r08 r08Var = this.b;
        switch (b) {
            case 0:
                r08Var.c = mgaVar;
                RectF rectF = r08Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    r08Var.h = rectF;
                }
                r08Var.c.a(rectF);
                es8 es8Var = r08Var.a;
                if (es8Var != null) {
                    es8Var.a0();
                    break;
                }
                break;
            default:
                if (mgaVar != null && r08Var.q == 0) {
                    r08Var.q = wqb.b(r08Var.g);
                }
                byte b2 = 0;
                if (r08Var.H == (mgaVar != null)) {
                    if (mgaVar != r08Var.d) {
                        r08Var.d = mgaVar;
                        es8 es8Var2 = r08Var.a;
                        if (es8Var2 != null) {
                            es8Var2.a0();
                            break;
                        }
                    }
                } else {
                    r08Var.H = mgaVar != null;
                    ValueAnimator valueAnimator = r08Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        r08Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(r08Var.I, r08Var.H ? 1.0f : 0.0f);
                    r08Var.K = ofFloat;
                    ofFloat.addUpdateListener(new m08(r08Var, b2));
                    r08Var.K.addListener(new q08(r08Var, b2));
                    r08Var.K.setInterpolator(v43.h);
                    r08Var.K.start();
                    r08Var.d = mgaVar;
                    es8 es8Var3 = r08Var.a;
                    if (es8Var3 != null) {
                        es8Var3.a0();
                    }
                    if (r08Var.H) {
                        yw0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
