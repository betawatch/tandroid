// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v18 b;
    public final /* synthetic */ qha c;

    public /* synthetic */ r18(v18 v18Var, qha qhaVar, byte b) {
        this.a = b;
        this.b = v18Var;
        this.c = qhaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qha qhaVar = this.c;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
                v18Var.c = qhaVar;
                RectF rectF = v18Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    v18Var.h = rectF;
                }
                v18Var.c.a(rectF);
                ic9 ic9Var = v18Var.a;
                if (ic9Var != null) {
                    ic9Var.f0();
                    break;
                }
                break;
            default:
                if (qhaVar != null && v18Var.q == 0) {
                    v18Var.q = bsb.b(v18Var.g);
                }
                byte b2 = 0;
                if (v18Var.H == (qhaVar != null)) {
                    if (qhaVar != v18Var.d) {
                        v18Var.d = qhaVar;
                        ic9 ic9Var2 = v18Var.a;
                        if (ic9Var2 != null) {
                            ic9Var2.f0();
                            break;
                        }
                    }
                } else {
                    v18Var.H = qhaVar != null;
                    ValueAnimator valueAnimator = v18Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        v18Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(v18Var.I, v18Var.H ? 1.0f : 0.0f);
                    v18Var.K = ofFloat;
                    ofFloat.addUpdateListener(new q18(v18Var, b2));
                    v18Var.K.addListener(new u18(v18Var, b2));
                    v18Var.K.setInterpolator(q53.h);
                    v18Var.K.start();
                    v18Var.d = qhaVar;
                    ic9 ic9Var3 = v18Var.a;
                    if (ic9Var3 != null) {
                        ic9Var3.f0();
                    }
                    if (v18Var.H) {
                        jx0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
