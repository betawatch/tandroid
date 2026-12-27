// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class u77 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e87 b;

    public /* synthetic */ u77(e87 e87Var, byte b) {
        this.a = b;
        this.b = e87Var;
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
                e87 e87Var = this.b;
                OverlayListView overlayListView = e87Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ya8 ya8Var = (ya8) obj;
                    if (!ya8Var.j) {
                        ya8Var.i = overlayListView.getDrawingTime();
                        ya8Var.j = true;
                    }
                }
                e87Var.Y.postDelayed(e87Var.I0, e87Var.B0);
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
