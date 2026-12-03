// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class k9a extends r8a {
    public final /* synthetic */ gib O;
    public final /* synthetic */ q9a P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9a(q9a q9aVar, gib gibVar, Context context) {
        super(context);
        this.P = q9aVar;
        this.O = gibVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new p8a(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, lo2.o(-16777216, ds7.p2)});
    }

    @Override // r8a
    public final void b(int i) {
        cib cibVar;
        q9a q9aVar = this.P;
        l9a l9aVar = q9aVar.F;
        if (q9aVar.x) {
            return;
        }
        if (l9aVar.getCurrentItem() != i) {
            try {
                l9aVar.x(i, false);
            } catch (Throwable th) {
                ue4.g(th, true);
                l9aVar.getAdapter().g();
                l9aVar.x(i, false);
            }
        }
        gib gibVar = this.O;
        if (gibVar.O0 == null || (cibVar = gibVar.u0) == null) {
            return;
        }
        if (i < 10) {
            cibVar.j(false);
        } else if (i >= this.F.size() - 10) {
            gibVar.u0.j(true);
        }
    }
}
