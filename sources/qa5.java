// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qa5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pj4) obj).run();
                break;
            case 1:
                ((e46) obj).d();
                break;
            case 2:
                String str = LaunchActivity.D1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = qs9.l(measuredHeight, "height = ", " displayHeight = ");
                Point point = bm.q;
                o40.q(point.y, l);
                int i = (measuredHeight - bm.n) - bm.m;
                if (i > bm.M(100.0f) && i < point.y && bm.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (o21.a) {
                        o40.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                y0c y0cVar = (y0c) obj;
                y0cVar.R = SystemClock.elapsedRealtime() + 1500;
                y0cVar.m0.invalidate();
                break;
            default:
                y5d y5dVar = (y5d) obj;
                PopupWindow popupWindow = y5dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    y5dVar.c();
                    break;
                }
                break;
        }
    }
}
