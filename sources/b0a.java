// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0a b;

    public /* synthetic */ b0a(c0a c0aVar, byte b) {
        this.a = b;
        this.b = c0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c0a c0aVar = this.b;
        switch (b) {
            case 0:
                c0aVar.requestLayout();
                break;
            default:
                d0a d0aVar = c0aVar.P;
                OverScroller overScroller = c0aVar.r;
                if (!overScroller.computeScrollOffset()) {
                    if (d0aVar.e0 + d0aVar.i0 < a.getCurrentActionBarHeight() + d0aVar.R.b && d0aVar.i0 > (-c0aVar.f())) {
                        c0aVar.l(-c0aVar.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -c0aVar.f();
                    float f2 = currY;
                    c0aVar.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        c0aVar.postOnAnimation(c0aVar.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), bm.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), bm.M(2400.0f));
                        overScroller.abortAnimation();
                        c0aVar.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
