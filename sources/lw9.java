// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw9 b;

    public /* synthetic */ lw9(mw9 mw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                mw9Var.requestLayout();
                break;
            default:
                nw9 nw9Var = mw9Var.P;
                OverScroller overScroller = mw9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (nw9Var.e0 + nw9Var.i0 < a.getCurrentActionBarHeight() + nw9Var.R.b && nw9Var.i0 > (-mw9Var.f())) {
                        mw9Var.l(-mw9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -mw9Var.f();
                    float f2 = currY;
                    mw9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        mw9Var.postOnAnimation(mw9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), ol.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), ol.M(2400.0f));
                        overScroller.abortAnimation();
                        mw9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
