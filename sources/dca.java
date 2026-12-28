// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class dca extends kba {
    public final /* synthetic */ qkb R;
    public final /* synthetic */ jca S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dca(jca jcaVar, qkb qkbVar, Context context) {
        super(context);
        this.S = jcaVar;
        this.R = qkbVar;
        this.x = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = new GestureDetector(new iba(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, ro2.p(-16777216, yv7.p2)});
    }

    @Override // kba
    public final void b(int i) {
        mkb mkbVar;
        jca jcaVar = this.S;
        eca ecaVar = jcaVar.I;
        if (jcaVar.x) {
            return;
        }
        if (ecaVar.getCurrentItem() != i) {
            try {
                ecaVar.x(i, false);
            } catch (Throwable th) {
                tg4.g(th, true);
                ecaVar.getAdapter().g();
                ecaVar.x(i, false);
            }
        }
        qkb qkbVar = this.R;
        if (qkbVar.R0 == null || (mkbVar = qkbVar.x0) == null) {
            return;
        }
        if (i < 10) {
            mkbVar.c(false);
        } else if (i >= this.I.size() - 10) {
            qkbVar.x0.c(true);
        }
    }
}
