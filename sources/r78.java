// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v78 b;
    public final /* synthetic */ coa c;

    public /* synthetic */ r78(v78 v78Var, coa coaVar, byte b) {
        this.a = b;
        this.b = v78Var;
        this.c = coaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        coa coaVar = this.c;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                v78Var.c = coaVar;
                RectF rectF = v78Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    v78Var.h = rectF;
                }
                v78Var.c.a(rectF);
                hm8 hm8Var = v78Var.a;
                if (hm8Var != null) {
                    hm8Var.A2();
                    break;
                }
                break;
            default:
                if (coaVar != null && v78Var.q == 0) {
                    v78Var.q = nzb.b(v78Var.g);
                }
                byte b2 = 0;
                if (v78Var.H == (coaVar != null)) {
                    if (coaVar != v78Var.d) {
                        v78Var.d = coaVar;
                        hm8 hm8Var2 = v78Var.a;
                        if (hm8Var2 != null) {
                            hm8Var2.A2();
                            break;
                        }
                    }
                } else {
                    v78Var.H = coaVar != null;
                    ValueAnimator valueAnimator = v78Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        v78Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(v78Var.I, v78Var.H ? 1.0f : 0.0f);
                    v78Var.K = ofFloat;
                    ofFloat.addUpdateListener(new q78(v78Var, b2));
                    v78Var.K.addListener(new u78(v78Var, b2));
                    v78Var.K.setInterpolator(a73.h);
                    v78Var.K.start();
                    v78Var.d = coaVar;
                    hm8 hm8Var3 = v78Var.a;
                    if (hm8Var3 != null) {
                        hm8Var3.A2();
                    }
                    if (v78Var.H) {
                        cy0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
