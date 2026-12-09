// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cz9 b;

    public /* synthetic */ bz9(cz9 cz9Var, byte b) {
        this.a = b;
        this.b = cz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cz9 cz9Var = this.b;
        switch (b) {
            case 0:
                cz9Var.requestLayout();
                break;
            default:
                dz9 dz9Var = cz9Var.P;
                OverScroller overScroller = cz9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (dz9Var.e0 + dz9Var.i0 < a.getCurrentActionBarHeight() + dz9Var.R.b && dz9Var.i0 > (-cz9Var.f())) {
                        cz9Var.l(-cz9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -cz9Var.f();
                    float f2 = currY;
                    cz9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        cz9Var.postOnAnimation(cz9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), bm.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), bm.M(2400.0f));
                        overScroller.abortAnimation();
                        cz9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
