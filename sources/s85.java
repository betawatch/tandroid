// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class s85 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ei4) obj).run();
                break;
            case 1:
                ((c26) obj).d();
                break;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = to9.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = ul.q;
                f10.q(point.y, m);
                int i = (measuredHeight - ul.n) - ul.m;
                if (i > ul.M(100.0f) && i < point.y && ul.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (j21.a) {
                        f10.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                jyb jybVar = (jyb) obj;
                jybVar.R = SystemClock.elapsedRealtime() + 1500;
                jybVar.m0.invalidate();
                break;
            default:
                i3d i3dVar = (i3d) obj;
                PopupWindow popupWindow = i3dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    i3dVar.c();
                    break;
                }
                break;
        }
    }
}
