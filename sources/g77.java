// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g77 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q77 b;

    public /* synthetic */ g77(q77 q77Var, byte b) {
        this.a = b;
        this.b = q77Var;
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
                q77 q77Var = this.b;
                OverlayListView overlayListView = q77Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    aa8 aa8Var = (aa8) obj;
                    if (!aa8Var.j) {
                        aa8Var.i = overlayListView.getDrawingTime();
                        aa8Var.j = true;
                    }
                }
                q77Var.Y.postDelayed(q77Var.I0, q77Var.B0);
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
