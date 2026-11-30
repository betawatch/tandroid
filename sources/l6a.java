// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class l6a extends s5a {
    public final /* synthetic */ cfb O;
    public final /* synthetic */ r6a P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6a(r6a r6aVar, cfb cfbVar, Context context) {
        super(context);
        this.P = r6aVar;
        this.O = cfbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new q5a(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, en2.o(-16777216, ep7.p2)});
    }

    @Override // s5a
    public final void b(int i) {
        yeb yebVar;
        r6a r6aVar = this.P;
        m6a m6aVar = r6aVar.F;
        if (r6aVar.x) {
            return;
        }
        if (m6aVar.getCurrentItem() != i) {
            try {
                m6aVar.x(i, false);
            } catch (Throwable th) {
                yc4.g(th, true);
                m6aVar.getAdapter().g();
                m6aVar.x(i, false);
            }
        }
        cfb cfbVar = this.O;
        if (cfbVar.O0 == null || (yebVar = cfbVar.u0) == null) {
            return;
        }
        if (i < 10) {
            yebVar.f(false);
        } else if (i >= this.F.size() - 10) {
            cfbVar.u0.f(true);
        }
    }
}
