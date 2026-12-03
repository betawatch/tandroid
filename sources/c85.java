// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c85 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((oh4) obj).run();
                break;
            case 1:
                ((m16) obj).d();
                break;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = cn9.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = ol.q;
                z00.q(point.y, m);
                int i = (measuredHeight - ol.n) - ol.m;
                if (i > ol.M(100.0f) && i < point.y && ol.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (d21.a) {
                        z00.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                mwb mwbVar = (mwb) obj;
                mwbVar.R = SystemClock.elapsedRealtime() + 1500;
                mwbVar.m0.invalidate();
                break;
            default:
                k1d k1dVar = (k1d) obj;
                PopupWindow popupWindow = k1dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    k1dVar.c();
                    break;
                }
                break;
        }
    }
}
