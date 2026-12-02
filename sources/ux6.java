// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ux6 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey6 b;

    public /* synthetic */ ux6(ey6 ey6Var, byte b) {
        this.a = b;
        this.b = ey6Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        switch (this.a) {
            case 0:
                this.b.j(true);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        byte b = this.a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        switch (this.a) {
            case 0:
                break;
            default:
                ey6 ey6Var = this.b;
                OverlayListView overlayListView = ey6Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    uy7 uy7Var = (uy7) obj;
                    if (!uy7Var.j) {
                        uy7Var.i = overlayListView.getDrawingTime();
                        uy7Var.j = true;
                    }
                }
                ey6Var.V.postDelayed(ey6Var.F0, ey6Var.y0);
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }
}
