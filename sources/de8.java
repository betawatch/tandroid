// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class de8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ he8 b;
    public final /* synthetic */ sva c;

    public /* synthetic */ de8(he8 he8Var, sva svaVar, byte b) {
        this.a = b;
        this.b = he8Var;
        this.c = svaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sva svaVar = this.c;
        he8 he8Var = this.b;
        switch (b) {
            case 0:
                he8Var.c = svaVar;
                RectF rectF = he8Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    he8Var.h = rectF;
                }
                he8Var.c.a(rectF);
                dw8 dw8Var = he8Var.a;
                if (dw8Var != null) {
                    dw8Var.k2();
                    break;
                }
                break;
            default:
                if (svaVar != null && he8Var.q == 0) {
                    he8Var.q = j7c.b(he8Var.g);
                }
                byte b2 = 0;
                if (he8Var.H == (svaVar != null)) {
                    if (svaVar != he8Var.d) {
                        he8Var.d = svaVar;
                        dw8 dw8Var2 = he8Var.a;
                        if (dw8Var2 != null) {
                            dw8Var2.k2();
                            break;
                        }
                    }
                } else {
                    he8Var.H = svaVar != null;
                    ValueAnimator valueAnimator = he8Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        he8Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(he8Var.I, he8Var.H ? 1.0f : 0.0f);
                    he8Var.K = ofFloat;
                    ofFloat.addUpdateListener(new ce8(he8Var, b2));
                    he8Var.K.addListener(new ge8(he8Var, b2));
                    he8Var.K.setInterpolator(m93.h);
                    he8Var.K.start();
                    he8Var.d = svaVar;
                    dw8 dw8Var3 = he8Var.a;
                    if (dw8Var3 != null) {
                        dw8Var3.k2();
                    }
                    if (he8Var.H) {
                        tz0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
