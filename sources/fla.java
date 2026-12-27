// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fla extends mka {
    public final /* synthetic */ gvb R;
    public final /* synthetic */ lla S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fla(lla llaVar, gvb gvbVar, Context context) {
        super(context);
        this.S = llaVar;
        this.R = gvbVar;
        this.x = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = new GestureDetector(new kka(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, fr2.p(-16777216, q28.p2)});
    }

    @Override // mka
    public final void b(int i) {
        cvb cvbVar;
        lla llaVar = this.S;
        gla glaVar = llaVar.I;
        if (llaVar.x) {
            return;
        }
        if (glaVar.getCurrentItem() != i) {
            try {
                glaVar.x(i, false);
            } catch (Throwable th) {
                lk4.g(th, true);
                glaVar.getAdapter().g();
                glaVar.x(i, false);
            }
        }
        gvb gvbVar = this.R;
        if (gvbVar.R0 == null || (cvbVar = gvbVar.x0) == null) {
            return;
        }
        if (i < 10) {
            cvbVar.g(false);
        } else if (i >= this.I.size() - 10) {
            gvbVar.x0.g(true);
        }
    }
}
