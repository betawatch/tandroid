// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd8 b;
    public final /* synthetic */ sua c;

    public /* synthetic */ dd8(hd8 hd8Var, sua suaVar, byte b) {
        this.a = b;
        this.b = hd8Var;
        this.c = suaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sua suaVar = this.c;
        hd8 hd8Var = this.b;
        switch (b) {
            case 0:
                hd8Var.c = suaVar;
                RectF rectF = hd8Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    hd8Var.h = rectF;
                }
                hd8Var.c.a(rectF);
                dv8 dv8Var = hd8Var.a;
                if (dv8Var != null) {
                    dv8Var.k2();
                    break;
                }
                break;
            default:
                if (suaVar != null && hd8Var.q == 0) {
                    hd8Var.q = c6c.b(hd8Var.g);
                }
                byte b2 = 0;
                if (hd8Var.H == (suaVar != null)) {
                    if (suaVar != hd8Var.d) {
                        hd8Var.d = suaVar;
                        dv8 dv8Var2 = hd8Var.a;
                        if (dv8Var2 != null) {
                            dv8Var2.k2();
                            break;
                        }
                    }
                } else {
                    hd8Var.H = suaVar != null;
                    ValueAnimator valueAnimator = hd8Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        hd8Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(hd8Var.I, hd8Var.H ? 1.0f : 0.0f);
                    hd8Var.K = ofFloat;
                    ofFloat.addUpdateListener(new cd8(hd8Var, b2));
                    hd8Var.K.addListener(new gd8(hd8Var, b2));
                    hd8Var.K.setInterpolator(k93.h);
                    hd8Var.K.start();
                    hd8Var.d = suaVar;
                    dv8 dv8Var3 = hd8Var.a;
                    if (dv8Var3 != null) {
                        dv8Var3.k2();
                    }
                    if (hd8Var.H) {
                        sz0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
