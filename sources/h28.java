// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l28 b;
    public final /* synthetic */ gia c;

    public /* synthetic */ h28(l28 l28Var, gia giaVar, byte b) {
        this.a = b;
        this.b = l28Var;
        this.c = giaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gia giaVar = this.c;
        l28 l28Var = this.b;
        switch (b) {
            case 0:
                l28Var.c = giaVar;
                RectF rectF = l28Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    l28Var.h = rectF;
                }
                l28Var.c.a(rectF);
                xt8 xt8Var = l28Var.a;
                if (xt8Var != null) {
                    xt8Var.Z();
                    break;
                }
                break;
            default:
                if (giaVar != null && l28Var.q == 0) {
                    l28Var.q = vsb.b(l28Var.g);
                }
                byte b2 = 0;
                if (l28Var.H == (giaVar != null)) {
                    if (giaVar != l28Var.d) {
                        l28Var.d = giaVar;
                        xt8 xt8Var2 = l28Var.a;
                        if (xt8Var2 != null) {
                            xt8Var2.Z();
                            break;
                        }
                    }
                } else {
                    l28Var.H = giaVar != null;
                    ValueAnimator valueAnimator = l28Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        l28Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(l28Var.I, l28Var.H ? 1.0f : 0.0f);
                    l28Var.K = ofFloat;
                    ofFloat.addUpdateListener(new g28(l28Var, b2));
                    l28Var.K.addListener(new k28(l28Var, b2));
                    l28Var.K.setInterpolator(j63.h);
                    l28Var.K.start();
                    l28Var.d = giaVar;
                    xt8 xt8Var3 = l28Var.a;
                    if (xt8Var3 != null) {
                        xt8Var3.Z();
                    }
                    if (l28Var.H) {
                        vx0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
