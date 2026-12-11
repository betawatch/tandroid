// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty9 b;

    public /* synthetic */ sy9(ty9 ty9Var, byte b) {
        this.a = b;
        this.b = ty9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ty9 ty9Var = this.b;
        switch (b) {
            case 0:
                ty9Var.requestLayout();
                break;
            default:
                uy9 uy9Var = ty9Var.P;
                OverScroller overScroller = ty9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (uy9Var.e0 + uy9Var.i0 < a.getCurrentActionBarHeight() + uy9Var.R.b && uy9Var.i0 > (-ty9Var.f())) {
                        ty9Var.l(-ty9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -ty9Var.f();
                    float f2 = currY;
                    ty9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        ty9Var.postOnAnimation(ty9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), am.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), am.M(2400.0f));
                        overScroller.abortAnimation();
                        ty9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
