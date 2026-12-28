// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i68 b;
    public final /* synthetic */ ala c;

    public /* synthetic */ e68(i68 i68Var, ala alaVar, byte b) {
        this.a = b;
        this.b = i68Var;
        this.c = alaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ala alaVar = this.c;
        i68 i68Var = this.b;
        switch (b) {
            case 0:
                i68Var.c = alaVar;
                RectF rectF = i68Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    i68Var.h = rectF;
                }
                i68Var.c.a(rectF);
                p77 p77Var = i68Var.a;
                if (p77Var != null) {
                    p77Var.e0();
                    break;
                }
                break;
            default:
                if (alaVar != null && i68Var.q == 0) {
                    i68Var.q = zhe.b(i68Var.g);
                }
                byte b2 = 0;
                if (i68Var.H == (alaVar != null)) {
                    if (alaVar != i68Var.d) {
                        i68Var.d = alaVar;
                        p77 p77Var2 = i68Var.a;
                        if (p77Var2 != null) {
                            p77Var2.e0();
                            break;
                        }
                    }
                } else {
                    i68Var.H = alaVar != null;
                    ValueAnimator valueAnimator = i68Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        i68Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(i68Var.I, i68Var.H ? 1.0f : 0.0f);
                    i68Var.K = ofFloat;
                    ofFloat.addUpdateListener(new d68(i68Var, b2));
                    i68Var.K.addListener(new h68(i68Var, b2));
                    i68Var.K.setInterpolator(h63.h);
                    i68Var.K.start();
                    i68Var.d = alaVar;
                    p77 p77Var3 = i68Var.a;
                    if (p77Var3 != null) {
                        p77Var3.e0();
                    }
                    if (i68Var.H) {
                        oy0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
