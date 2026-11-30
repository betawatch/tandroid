// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i55 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i55(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((of4) obj).run();
                break;
            case 1:
                ((sy5) obj).d();
                break;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = ck9.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = gl.q;
                b00.q(point.y, m);
                int i = (measuredHeight - gl.n) - gl.m;
                if (i > gl.M(100.0f) && i < point.y && gl.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (g11.a) {
                        b00.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                ftb ftbVar = (ftb) obj;
                ftbVar.R = SystemClock.elapsedRealtime() + 1500;
                ftbVar.m0.invalidate();
                break;
            default:
                uxc uxcVar = (uxc) obj;
                PopupWindow popupWindow = uxcVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    uxcVar.c();
                    break;
                }
                break;
        }
    }
}
