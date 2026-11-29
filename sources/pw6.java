// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pw6 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw6 b;

    public /* synthetic */ pw6(zw6 zw6Var, byte b) {
        this.a = b;
        this.b = zw6Var;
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
                zw6 zw6Var = this.b;
                OverlayListView overlayListView = zw6Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    sw7 sw7Var = (sw7) obj;
                    if (!sw7Var.j) {
                        sw7Var.i = overlayListView.getDrawingTime();
                        sw7Var.j = true;
                    }
                }
                zw6Var.V.postDelayed(zw6Var.F0, zw6Var.y0);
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
