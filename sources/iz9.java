// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz9 b;

    public /* synthetic */ iz9(jz9 jz9Var, byte b) {
        this.a = b;
        this.b = jz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jz9 jz9Var = this.b;
        switch (b) {
            case 0:
                jz9Var.requestLayout();
                break;
            default:
                kz9 kz9Var = jz9Var.S;
                OverScroller overScroller = jz9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (kz9Var.h0 + kz9Var.l0 < a.getCurrentActionBarHeight() + kz9Var.U.b && kz9Var.l0 > (-jz9Var.f())) {
                        jz9Var.l(-jz9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -jz9Var.f();
                    float f2 = currY;
                    jz9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        jz9Var.postOnAnimation(jz9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), nm.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), nm.M(2400.0f));
                        overScroller.abortAnimation();
                        jz9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
