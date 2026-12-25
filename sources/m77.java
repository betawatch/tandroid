// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class m77 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w77 b;

    public /* synthetic */ m77(w77 w77Var, byte b) {
        this.a = b;
        this.b = w77Var;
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
                w77 w77Var = this.b;
                OverlayListView overlayListView = w77Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    fa8 fa8Var = (fa8) obj;
                    if (!fa8Var.j) {
                        fa8Var.i = overlayListView.getDrawingTime();
                        fa8Var.j = true;
                    }
                }
                w77Var.Y.postDelayed(w77Var.I0, w77Var.B0);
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
