// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class s07 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c17 b;

    public /* synthetic */ s07(c17 c17Var, byte b) {
        this.a = b;
        this.b = c17Var;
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
                c17 c17Var = this.b;
                OverlayListView overlayListView = c17Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    v28 v28Var = (v28) obj;
                    if (!v28Var.j) {
                        v28Var.i = overlayListView.getDrawingTime();
                        v28Var.j = true;
                    }
                }
                c17Var.V.postDelayed(c17Var.F0, c17Var.y0);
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
