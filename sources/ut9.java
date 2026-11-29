// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt9 b;

    public /* synthetic */ ut9(vt9 vt9Var, byte b) {
        this.a = b;
        this.b = vt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vt9 vt9Var = this.b;
        switch (b) {
            case 0:
                vt9Var.requestLayout();
                break;
            default:
                wt9 wt9Var = vt9Var.P;
                OverScroller overScroller = vt9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (wt9Var.e0 + wt9Var.i0 < a.getCurrentActionBarHeight() + wt9Var.R.b && wt9Var.i0 > (-vt9Var.f())) {
                        vt9Var.l(-vt9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -vt9Var.f();
                    float f2 = currY;
                    vt9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        vt9Var.postOnAnimation(vt9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), hm.L(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), hm.L(2400.0f));
                        overScroller.abortAnimation();
                        vt9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
