// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q38 b;
    public final /* synthetic */ kga c;

    public /* synthetic */ m38(q38 q38Var, kga kgaVar, byte b) {
        this.a = b;
        this.b = q38Var;
        this.c = kgaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kga kgaVar = this.c;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.c = kgaVar;
                RectF rectF = q38Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    q38Var.h = rectF;
                }
                q38Var.c.a(rectF);
                g88 g88Var = q38Var.a;
                if (g88Var != null) {
                    g88Var.x0();
                    break;
                }
                break;
            default:
                if (kgaVar != null && q38Var.q == 0) {
                    q38Var.q = zte.b(q38Var.g);
                }
                byte b2 = 0;
                if (q38Var.H == (kgaVar != null)) {
                    if (kgaVar != q38Var.d) {
                        q38Var.d = kgaVar;
                        g88 g88Var2 = q38Var.a;
                        if (g88Var2 != null) {
                            g88Var2.x0();
                            break;
                        }
                    }
                } else {
                    q38Var.H = kgaVar != null;
                    ValueAnimator valueAnimator = q38Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        q38Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(q38Var.I, q38Var.H ? 1.0f : 0.0f);
                    q38Var.K = ofFloat;
                    ofFloat.addUpdateListener(new l38(q38Var, b2));
                    q38Var.K.addListener(new p38(q38Var, b2));
                    q38Var.K.setInterpolator(t43.h);
                    q38Var.K.start();
                    q38Var.d = kgaVar;
                    g88 g88Var3 = q38Var.a;
                    if (g88Var3 != null) {
                        g88Var3.x0();
                    }
                    if (q38Var.H) {
                        dy0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
