// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x48 b;
    public final /* synthetic */ oka c;

    public /* synthetic */ s48(x48 x48Var, oka okaVar, byte b) {
        this.a = b;
        this.b = x48Var;
        this.c = okaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oka okaVar = this.c;
        x48 x48Var = this.b;
        switch (b) {
            case 0:
                x48Var.c = okaVar;
                RectF rectF = x48Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    x48Var.h = rectF;
                }
                x48Var.c.a(rectF);
                q79 q79Var = x48Var.a;
                if (q79Var != null) {
                    q79Var.V();
                    break;
                }
                break;
            default:
                if (okaVar != null && x48Var.q == 0) {
                    x48Var.q = ivb.b(x48Var.g);
                }
                byte b2 = 0;
                if (x48Var.H == (okaVar != null)) {
                    if (okaVar != x48Var.d) {
                        x48Var.d = okaVar;
                        q79 q79Var2 = x48Var.a;
                        if (q79Var2 != null) {
                            q79Var2.V();
                            break;
                        }
                    }
                } else {
                    x48Var.H = okaVar != null;
                    ValueAnimator valueAnimator = x48Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        x48Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(x48Var.I, x48Var.H ? 1.0f : 0.0f);
                    x48Var.K = ofFloat;
                    ofFloat.addUpdateListener(new r48(x48Var, b2));
                    x48Var.K.addListener(new v48(x48Var, b2));
                    x48Var.K.setInterpolator(r63.h);
                    x48Var.K.start();
                    x48Var.d = okaVar;
                    q79 q79Var3 = x48Var.a;
                    if (q79Var3 != null) {
                        q79Var3.V();
                    }
                    if (x48Var.H) {
                        gy0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
