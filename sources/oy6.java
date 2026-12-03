// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class oy6 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yy6 b;

    public /* synthetic */ oy6(yy6 yy6Var, byte b) {
        this.a = b;
        this.b = yy6Var;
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
                yy6 yy6Var = this.b;
                OverlayListView overlayListView = yy6Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    kz7 kz7Var = (kz7) obj;
                    if (!kz7Var.j) {
                        kz7Var.i = overlayListView.getDrawingTime();
                        kz7Var.j = true;
                    }
                }
                yy6Var.V.postDelayed(yy6Var.F0, yy6Var.y0);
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
