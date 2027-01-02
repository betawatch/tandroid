// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p75 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pf4) obj).run();
                break;
            case 1:
                ((bz5) obj).d();
                break;
            case 2:
                String str = LaunchActivity.I1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = dja.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = pm.q;
                b50.q(point.y, m);
                int i = (measuredHeight - pm.n) - pm.m;
                if (i > pm.M(100.0f) && i < point.y && pm.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (i21.a) {
                        b50.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                oxe oxeVar = (oxe) obj;
                oxeVar.U = SystemClock.elapsedRealtime() + 1500;
                oxeVar.p0.invalidate();
                break;
            default:
                a4g a4gVar = (a4g) obj;
                PopupWindow popupWindow = a4gVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    a4gVar.c();
                    break;
                }
                break;
        }
    }
}
