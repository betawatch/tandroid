// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e68 b;
    public final /* synthetic */ ema c;

    public /* synthetic */ a68(e68 e68Var, ema emaVar, byte b) {
        this.a = b;
        this.b = e68Var;
        this.c = emaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ema emaVar = this.c;
        e68 e68Var = this.b;
        switch (b) {
            case 0:
                e68Var.c = emaVar;
                RectF rectF = e68Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    e68Var.h = rectF;
                }
                e68Var.c.a(rectF);
                lv8 lv8Var = e68Var.a;
                if (lv8Var != null) {
                    lv8Var.o2();
                    break;
                }
                break;
            default:
                if (emaVar != null && e68Var.q == 0) {
                    e68Var.q = gxb.b(e68Var.g);
                }
                byte b2 = 0;
                if (e68Var.H == (emaVar != null)) {
                    if (emaVar != e68Var.d) {
                        e68Var.d = emaVar;
                        lv8 lv8Var2 = e68Var.a;
                        if (lv8Var2 != null) {
                            lv8Var2.o2();
                            break;
                        }
                    }
                } else {
                    e68Var.H = emaVar != null;
                    ValueAnimator valueAnimator = e68Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        e68Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(e68Var.I, e68Var.H ? 1.0f : 0.0f);
                    e68Var.K = ofFloat;
                    ofFloat.addUpdateListener(new z58(e68Var, b2));
                    e68Var.K.addListener(new d68(e68Var, b2));
                    e68Var.K.setInterpolator(f73.h);
                    e68Var.K.start();
                    e68Var.d = emaVar;
                    lv8 lv8Var3 = e68Var.a;
                    if (lv8Var3 != null) {
                        lv8Var3.o2();
                    }
                    if (e68Var.H) {
                        gy0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
