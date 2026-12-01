// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i75 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((tg4) obj).run();
                break;
            case 1:
                ((s06) obj).d();
                break;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = nm9.l(measuredHeight, "height = ", " displayHeight = ");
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
                uvb uvbVar = (uvb) obj;
                uvbVar.R = SystemClock.elapsedRealtime() + 1500;
                uvbVar.m0.invalidate();
                break;
            default:
                q0d q0dVar = (q0d) obj;
                PopupWindow popupWindow = q0dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    q0dVar.c();
                    break;
                }
                break;
        }
    }
}
