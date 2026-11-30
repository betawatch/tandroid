// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt9 b;

    public /* synthetic */ mt9(nt9 nt9Var, byte b) {
        this.a = b;
        this.b = nt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nt9 nt9Var = this.b;
        switch (b) {
            case 0:
                nt9Var.requestLayout();
                break;
            default:
                ot9 ot9Var = nt9Var.P;
                OverScroller overScroller = nt9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (ot9Var.e0 + ot9Var.i0 < a.getCurrentActionBarHeight() + ot9Var.R.b && ot9Var.i0 > (-nt9Var.f())) {
                        nt9Var.l(-nt9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -nt9Var.f();
                    float f2 = currY;
                    nt9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        nt9Var.postOnAnimation(nt9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), gl.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), gl.M(2400.0f));
                        overScroller.abortAnimation();
                        nt9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
