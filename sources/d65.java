// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d65 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d65(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wf4) obj).run();
                break;
            case 1:
                ((nz5) obj).d();
                break;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = mk9.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = hm.q;
                b10.q(point.y, m);
                int i = (measuredHeight - hm.n) - hm.m;
                if (i > hm.L(100.0f) && i < point.y && hm.L(100.0f) + i > point.y) {
                    point.y = i;
                    if (f21.a) {
                        b10.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                stb stbVar = (stb) obj;
                stbVar.R = SystemClock.elapsedRealtime() + 1500;
                stbVar.m0.invalidate();
                break;
            default:
                eyc eycVar = (eyc) obj;
                PopupWindow popupWindow = eycVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    eycVar.c();
                    break;
                }
                break;
        }
    }
}
