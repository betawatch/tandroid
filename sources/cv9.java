// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dv9 b;

    public /* synthetic */ cv9(dv9 dv9Var, byte b) {
        this.a = b;
        this.b = dv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dv9 dv9Var = this.b;
        switch (b) {
            case 0:
                dv9Var.requestLayout();
                break;
            default:
                ev9 ev9Var = dv9Var.S;
                OverScroller overScroller = dv9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (ev9Var.h0 + ev9Var.l0 < a.getCurrentActionBarHeight() + ev9Var.U.b && ev9Var.l0 > (-dv9Var.f())) {
                        dv9Var.l(-dv9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -dv9Var.f();
                    float f2 = currY;
                    dv9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        dv9Var.postOnAnimation(dv9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), pm.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), pm.M(2400.0f));
                        overScroller.abortAnimation();
                        dv9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
