// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ig5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jn4) obj).run();
                break;
            case 1:
                ((ka6) obj).d();
                break;
            case 2:
                String str = LaunchActivity.I1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = ayb.l(measuredHeight, "height = ", " displayHeight = ");
                Point point = an.q;
                w50.q(point.y, l);
                int i = (measuredHeight - an.n) - an.m;
                if (i > an.M(100.0f) && i < point.y && an.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (a41.a) {
                        w50.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                jud judVar = (jud) obj;
                judVar.U = SystemClock.elapsedRealtime() + 1500;
                judVar.p0.invalidate();
                break;
            default:
                e2f e2fVar = (e2f) obj;
                PopupWindow popupWindow = e2fVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    e2fVar.c();
                    break;
                }
                break;
        }
    }
}
