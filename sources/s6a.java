// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class s6a extends z5a {
    public final /* synthetic */ lfb O;
    public final /* synthetic */ y6a P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6a(y6a y6aVar, lfb lfbVar, Context context) {
        super(context);
        this.P = y6aVar;
        this.O = lfbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new x5a(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, co2.p(-16777216, op7.p2)});
    }

    @Override // z5a
    public final void b(int i) {
        hfb hfbVar;
        y6a y6aVar = this.P;
        t6a t6aVar = y6aVar.F;
        if (y6aVar.x) {
            return;
        }
        if (t6aVar.getCurrentItem() != i) {
            try {
                t6aVar.x(i, false);
            } catch (Throwable th) {
                fd4.g(th, true);
                t6aVar.getAdapter().g();
                t6aVar.x(i, false);
            }
        }
        lfb lfbVar = this.O;
        if (lfbVar.O0 == null || (hfbVar = lfbVar.u0) == null) {
            return;
        }
        if (i < 10) {
            hfbVar.j(false);
        } else if (i >= this.F.size() - 10) {
            lfbVar.u0.j(true);
        }
    }
}
