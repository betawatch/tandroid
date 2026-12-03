// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ny6 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy6 b;

    public /* synthetic */ ny6(xy6 xy6Var, byte b) {
        this.a = b;
        this.b = xy6Var;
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
                xy6 xy6Var = this.b;
                OverlayListView overlayListView = xy6Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jz7 jz7Var = (jz7) obj;
                    if (!jz7Var.j) {
                        jz7Var.i = overlayListView.getDrawingTime();
                        jz7Var.j = true;
                    }
                }
                xy6Var.V.postDelayed(xy6Var.F0, xy6Var.y0);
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
