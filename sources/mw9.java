// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw9 b;

    public /* synthetic */ mw9(nw9 nw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                nw9Var.requestLayout();
                break;
            default:
                ow9 ow9Var = nw9Var.P;
                OverScroller overScroller = nw9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (ow9Var.e0 + ow9Var.i0 < a.getCurrentActionBarHeight() + ow9Var.R.b && ow9Var.i0 > (-nw9Var.f())) {
                        nw9Var.l(-nw9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -nw9Var.f();
                    float f2 = currY;
                    nw9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        nw9Var.postOnAnimation(nw9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), ol.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), ol.M(2400.0f));
                        overScroller.abortAnimation();
                        nw9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
