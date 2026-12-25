// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((on4) obj).run();
                break;
            case 1:
                ((pa6) obj).d();
                break;
            case 2:
                String str = LaunchActivity.I1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = bxb.l(measuredHeight, "height = ", " displayHeight = ");
                Point point = cn.q;
                y50.q(point.y, l);
                int i = (measuredHeight - cn.n) - cn.m;
                if (i > cn.M(100.0f) && i < point.y && cn.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (e41.a) {
                        y50.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                y9c y9cVar = (y9c) obj;
                y9cVar.U = SystemClock.elapsedRealtime() + 1500;
                y9cVar.p0.invalidate();
                break;
            default:
                nhd nhdVar = (nhd) obj;
                PopupWindow popupWindow = nhdVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    nhdVar.c();
                    break;
                }
                break;
        }
    }
}
