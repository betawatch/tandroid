// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc8 b;
    public final /* synthetic */ cua c;

    public /* synthetic */ oc8(sc8 sc8Var, cua cuaVar, byte b) {
        this.a = b;
        this.b = sc8Var;
        this.c = cuaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cua cuaVar = this.c;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.c = cuaVar;
                RectF rectF = sc8Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    sc8Var.h = rectF;
                }
                sc8Var.c.a(rectF);
                it8 it8Var = sc8Var.a;
                if (it8Var != null) {
                    it8Var.B1();
                    break;
                }
                break;
            default:
                if (cuaVar != null && sc8Var.q == 0) {
                    sc8Var.q = h5c.b(sc8Var.g);
                }
                byte b2 = 0;
                if (sc8Var.H == (cuaVar != null)) {
                    if (cuaVar != sc8Var.d) {
                        sc8Var.d = cuaVar;
                        it8 it8Var2 = sc8Var.a;
                        if (it8Var2 != null) {
                            it8Var2.B1();
                            break;
                        }
                    }
                } else {
                    sc8Var.H = cuaVar != null;
                    ValueAnimator valueAnimator = sc8Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        sc8Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(sc8Var.I, sc8Var.H ? 1.0f : 0.0f);
                    sc8Var.K = ofFloat;
                    ofFloat.addUpdateListener(new nc8(sc8Var, b2));
                    sc8Var.K.addListener(new rc8(sc8Var, b2));
                    sc8Var.K.setInterpolator(i83.h);
                    sc8Var.K.start();
                    sc8Var.d = cuaVar;
                    it8 it8Var3 = sc8Var.a;
                    if (it8Var3 != null) {
                        it8Var3.B1();
                    }
                    if (sc8Var.H) {
                        uy0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
