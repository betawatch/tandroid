// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((in4) obj).run();
                break;
            case 1:
                ((ia6) obj).d();
                break;
            case 2:
                String str = LaunchActivity.I1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = uwb.l(measuredHeight, "height = ", " displayHeight = ");
                Point point = an.q;
                w50.q(point.y, l);
                int i = (measuredHeight - an.n) - an.m;
                if (i > an.M(100.0f) && i < point.y && an.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (z31.a) {
                        w50.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                atd atdVar = (atd) obj;
                atdVar.U = SystemClock.elapsedRealtime() + 1500;
                atdVar.p0.invalidate();
                break;
            default:
                p0f p0fVar = (p0f) obj;
                PopupWindow popupWindow = p0fVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    p0fVar.c();
                    break;
                }
                break;
        }
    }
}
