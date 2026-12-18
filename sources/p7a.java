// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q7a b;

    public /* synthetic */ p7a(q7a q7aVar, byte b) {
        this.a = b;
        this.b = q7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q7a q7aVar = this.b;
        switch (b) {
            case 0:
                q7aVar.requestLayout();
                break;
            default:
                r7a r7aVar = q7aVar.S;
                OverScroller overScroller = q7aVar.r;
                if (!overScroller.computeScrollOffset()) {
                    if (r7aVar.h0 + r7aVar.l0 < a.getCurrentActionBarHeight() + r7aVar.U.b && r7aVar.l0 > (-q7aVar.f())) {
                        q7aVar.l(-q7aVar.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -q7aVar.f();
                    float f2 = currY;
                    q7aVar.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        q7aVar.postOnAnimation(q7aVar.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), cm.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), cm.M(2400.0f));
                        overScroller.abortAnimation();
                        q7aVar.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
