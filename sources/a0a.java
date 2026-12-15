// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b0a b;

    public /* synthetic */ a0a(b0a b0aVar, byte b) {
        this.a = b;
        this.b = b0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                b0aVar.requestLayout();
                break;
            default:
                c0a c0aVar = b0aVar.P;
                OverScroller overScroller = b0aVar.r;
                if (!overScroller.computeScrollOffset()) {
                    if (c0aVar.e0 + c0aVar.i0 < a.getCurrentActionBarHeight() + c0aVar.R.b && c0aVar.i0 > (-b0aVar.f())) {
                        b0aVar.l(-b0aVar.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -b0aVar.f();
                    float f2 = currY;
                    b0aVar.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        b0aVar.postOnAnimation(b0aVar.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), bm.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), bm.M(2400.0f));
                        overScroller.abortAnimation();
                        b0aVar.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
