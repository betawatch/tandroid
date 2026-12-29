// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class b1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1a b;

    public /* synthetic */ b1a(c1a c1aVar, byte b) {
        this.a = b;
        this.b = c1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c1a c1aVar = this.b;
        switch (b) {
            case 0:
                c1aVar.requestLayout();
                break;
            default:
                d1a d1aVar = c1aVar.S;
                OverScroller overScroller = c1aVar.r;
                if (!overScroller.computeScrollOffset()) {
                    if (d1aVar.h0 + d1aVar.l0 < a.getCurrentActionBarHeight() + d1aVar.U.b && d1aVar.l0 > (-c1aVar.f())) {
                        c1aVar.l(-c1aVar.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -c1aVar.f();
                    float f2 = currY;
                    c1aVar.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        c1aVar.postOnAnimation(c1aVar.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), nm.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), nm.M(2400.0f));
                        overScroller.abortAnimation();
                        c1aVar.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
