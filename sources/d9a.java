// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9a b;

    public /* synthetic */ d9a(e9a e9aVar, byte b) {
        this.a = b;
        this.b = e9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e9a e9aVar = this.b;
        switch (b) {
            case 0:
                e9aVar.requestLayout();
                break;
            default:
                f9a f9aVar = e9aVar.S;
                OverScroller overScroller = e9aVar.r;
                if (!overScroller.computeScrollOffset()) {
                    if (f9aVar.h0 + f9aVar.l0 < a.getCurrentActionBarHeight() + f9aVar.U.b && f9aVar.l0 > (-e9aVar.f())) {
                        e9aVar.l(-e9aVar.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -e9aVar.f();
                    float f2 = currY;
                    e9aVar.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        e9aVar.postOnAnimation(e9aVar.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), cn.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), cn.M(2400.0f));
                        overScroller.abortAnimation();
                        e9aVar.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
