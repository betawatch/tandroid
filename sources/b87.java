// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class b87 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l87 b;

    public /* synthetic */ b87(l87 l87Var, byte b) {
        this.a = b;
        this.b = l87Var;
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
                l87 l87Var = this.b;
                OverlayListView overlayListView = l87Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    cb8 cb8Var = (cb8) obj;
                    if (!cb8Var.j) {
                        cb8Var.i = overlayListView.getDrawingTime();
                        cb8Var.j = true;
                    }
                }
                l87Var.Y.postDelayed(l87Var.I0, l87Var.B0);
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
