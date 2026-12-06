// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy9 b;

    public /* synthetic */ fy9(gy9 gy9Var, byte b) {
        this.a = b;
        this.b = gy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gy9 gy9Var = this.b;
        switch (b) {
            case 0:
                gy9Var.requestLayout();
                break;
            default:
                hy9 hy9Var = gy9Var.P;
                OverScroller overScroller = gy9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (hy9Var.e0 + hy9Var.i0 < a.getCurrentActionBarHeight() + hy9Var.R.b && hy9Var.i0 > (-gy9Var.f())) {
                        gy9Var.l(-gy9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -gy9Var.f();
                    float f2 = currY;
                    gy9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        gy9Var.postOnAnimation(gy9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), ul.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), ul.M(2400.0f));
                        overScroller.abortAnimation();
                        gy9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
