// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class d8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e8a b;

    public /* synthetic */ d8a(e8a e8aVar, byte b) {
        this.a = b;
        this.b = e8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                e8aVar.requestLayout();
                break;
            default:
                f8a f8aVar = e8aVar.S;
                OverScroller overScroller = e8aVar.r;
                if (!overScroller.computeScrollOffset()) {
                    if (f8aVar.h0 + f8aVar.l0 < a.getCurrentActionBarHeight() + f8aVar.U.b && f8aVar.l0 > (-e8aVar.f())) {
                        e8aVar.l(-e8aVar.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -e8aVar.f();
                    float f2 = currY;
                    e8aVar.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        e8aVar.postOnAnimation(e8aVar.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), cn.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), cn.M(2400.0f));
                        overScroller.abortAnimation();
                        e8aVar.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
