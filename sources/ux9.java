// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx9 b;

    public /* synthetic */ ux9(vx9 vx9Var, byte b) {
        this.a = b;
        this.b = vx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vx9 vx9Var = this.b;
        switch (b) {
            case 0:
                vx9Var.requestLayout();
                break;
            default:
                wx9 wx9Var = vx9Var.P;
                OverScroller overScroller = vx9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (wx9Var.e0 + wx9Var.i0 < a.getCurrentActionBarHeight() + wx9Var.R.b && wx9Var.i0 > (-vx9Var.f())) {
                        vx9Var.l(-vx9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -vx9Var.f();
                    float f2 = currY;
                    vx9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        vx9Var.postOnAnimation(vx9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), pl.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), pl.M(2400.0f));
                        overScroller.abortAnimation();
                        vx9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
