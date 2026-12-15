// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e0a b;

    public /* synthetic */ d0a(e0a e0aVar, byte b) {
        this.a = b;
        this.b = e0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e0a e0aVar = this.b;
        switch (b) {
            case 0:
                e0aVar.requestLayout();
                break;
            default:
                f0a f0aVar = e0aVar.P;
                OverScroller overScroller = e0aVar.r;
                if (!overScroller.computeScrollOffset()) {
                    if (f0aVar.e0 + f0aVar.i0 < a.getCurrentActionBarHeight() + f0aVar.R.b && f0aVar.i0 > (-e0aVar.f())) {
                        e0aVar.l(-e0aVar.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -e0aVar.f();
                    float f2 = currY;
                    e0aVar.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        e0aVar.postOnAnimation(e0aVar.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), bm.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), bm.M(2400.0f));
                        overScroller.abortAnimation();
                        e0aVar.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
