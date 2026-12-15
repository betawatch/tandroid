// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ na5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mj4) obj).run();
                break;
            case 1:
                ((b46) obj).d();
                break;
            case 2:
                String str = LaunchActivity.D1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = ms9.l(measuredHeight, "height = ", " displayHeight = ");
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
                p0c p0cVar = (p0c) obj;
                p0cVar.R = SystemClock.elapsedRealtime() + 1500;
                p0cVar.m0.invalidate();
                break;
            default:
                m5d m5dVar = (m5d) obj;
                PopupWindow popupWindow = m5dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    m5dVar.c();
                    break;
                }
                break;
        }
    }
}
