// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uq9 b;

    public /* synthetic */ tq9(uq9 uq9Var, byte b) {
        this.a = b;
        this.b = uq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uq9 uq9Var = this.b;
        switch (b) {
            case 0:
                uq9Var.requestLayout();
                break;
            default:
                vq9 vq9Var = uq9Var.S;
                OverScroller overScroller = uq9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (vq9Var.h0 + vq9Var.l0 < a.getCurrentActionBarHeight() + vq9Var.U.b && vq9Var.l0 > (-uq9Var.f())) {
                        uq9Var.l(-uq9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -uq9Var.f();
                    float f2 = currY;
                    uq9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        uq9Var.postOnAnimation(uq9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), pm.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), pm.M(2400.0f));
                        overScroller.abortAnimation();
                        uq9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
