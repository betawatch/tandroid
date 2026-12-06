// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fz6 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz6 b;

    public /* synthetic */ fz6(pz6 pz6Var, byte b) {
        this.a = b;
        this.b = pz6Var;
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
                pz6 pz6Var = this.b;
                OverlayListView overlayListView = pz6Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    z08 z08Var = (z08) obj;
                    if (!z08Var.j) {
                        z08Var.i = overlayListView.getDrawingTime();
                        z08Var.j = true;
                    }
                }
                pz6Var.V.postDelayed(pz6Var.F0, pz6Var.y0);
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
