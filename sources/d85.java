// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class d85 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ph4) obj).run();
                break;
            case 1:
                ((n16) obj).d();
                break;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = dn9.m(measuredHeight, "height = ", " displayHeight = ");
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
                nwb nwbVar = (nwb) obj;
                nwbVar.R = SystemClock.elapsedRealtime() + 1500;
                nwbVar.m0.invalidate();
                break;
            default:
                l1d l1dVar = (l1d) obj;
                PopupWindow popupWindow = l1dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    l1dVar.c();
                    break;
                }
                break;
        }
    }
}
