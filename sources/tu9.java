// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uu9 b;

    public /* synthetic */ tu9(uu9 uu9Var, byte b) {
        this.a = b;
        this.b = uu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uu9 uu9Var = this.b;
        switch (b) {
            case 0:
                uu9Var.requestLayout();
                break;
            default:
                vu9 vu9Var = uu9Var.P;
                OverScroller overScroller = uu9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (vu9Var.e0 + vu9Var.i0 < a.getCurrentActionBarHeight() + vu9Var.R.b && vu9Var.i0 > (-uu9Var.f())) {
                        uu9Var.l(-uu9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -uu9Var.f();
                    float f2 = currY;
                    uu9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        uu9Var.postOnAnimation(uu9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), hl.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), hl.M(2400.0f));
                        overScroller.abortAnimation();
                        uu9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
