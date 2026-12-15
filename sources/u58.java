// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y58 b;
    public final /* synthetic */ yla c;

    public /* synthetic */ u58(y58 y58Var, yla ylaVar, byte b) {
        this.a = b;
        this.b = y58Var;
        this.c = ylaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yla ylaVar = this.c;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.c = ylaVar;
                RectF rectF = y58Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    y58Var.h = rectF;
                }
                y58Var.c.a(rectF);
                fv8 fv8Var = y58Var.a;
                if (fv8Var != null) {
                    fv8Var.o2();
                    break;
                }
                break;
            default:
                if (ylaVar != null && y58Var.q == 0) {
                    y58Var.q = vwb.b(y58Var.g);
                }
                byte b2 = 0;
                if (y58Var.H == (ylaVar != null)) {
                    if (ylaVar != y58Var.d) {
                        y58Var.d = ylaVar;
                        fv8 fv8Var2 = y58Var.a;
                        if (fv8Var2 != null) {
                            fv8Var2.o2();
                            break;
                        }
                    }
                } else {
                    y58Var.H = ylaVar != null;
                    ValueAnimator valueAnimator = y58Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        y58Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(y58Var.I, y58Var.H ? 1.0f : 0.0f);
                    y58Var.K = ofFloat;
                    ofFloat.addUpdateListener(new t58(y58Var, b2));
                    y58Var.K.addListener(new x58(y58Var, b2));
                    y58Var.K.setInterpolator(f73.h);
                    y58Var.K.start();
                    y58Var.d = ylaVar;
                    fv8 fv8Var3 = y58Var.a;
                    if (fv8Var3 != null) {
                        fv8Var3.o2();
                    }
                    if (y58Var.H) {
                        gy0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
