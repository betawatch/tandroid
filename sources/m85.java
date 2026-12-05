// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m85 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ai4) obj).run();
                break;
            case 1:
                ((x16) obj).d();
                break;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder l = io9.l(measuredHeight, "height = ", " displayHeight = ");
                Point point = pl.q;
                a10.q(point.y, l);
                int i = (measuredHeight - pl.n) - pl.m;
                if (i > pl.M(100.0f) && i < point.y && pl.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (e21.a) {
                        a10.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                cyb cybVar = (cyb) obj;
                cybVar.R = SystemClock.elapsedRealtime() + 1500;
                cybVar.m0.invalidate();
                break;
            default:
                b3d b3dVar = (b3d) obj;
                PopupWindow popupWindow = b3dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    b3dVar.c();
                    break;
                }
                break;
        }
    }
}
