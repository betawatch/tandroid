// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j75 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ug4) obj).run();
                break;
            case 1:
                ((t06) obj).d();
                break;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = mm9.l(measuredHeight, "height = ", " displayHeight = ");
                Point point = gl.q;
                m00.q(point.y, l);
                int i = (measuredHeight - gl.n) - gl.m;
                if (i > gl.M(100.0f) && i < point.y && gl.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (r11.a) {
                        m00.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                svb svbVar = (svb) obj;
                svbVar.R = SystemClock.elapsedRealtime() + 1500;
                svbVar.m0.invalidate();
                break;
            default:
                p0d p0dVar = (p0d) obj;
                PopupWindow popupWindow = p0dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    p0dVar.c();
                    break;
                }
                break;
        }
    }
}
