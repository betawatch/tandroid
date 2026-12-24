// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nma extends ula {
    public final /* synthetic */ lwb R;
    public final /* synthetic */ tma S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nma(tma tmaVar, lwb lwbVar, Context context) {
        super(context);
        this.S = tmaVar;
        this.R = lwbVar;
        this.x = -1;
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.M = new GestureDetector(new sla(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, or2.p(-16777216, j38.p2)});
    }

    @Override // ula
    public final void b(int i) {
        hwb hwbVar;
        tma tmaVar = this.S;
        oma omaVar = tmaVar.I;
        if (tmaVar.x) {
            return;
        }
        if (omaVar.getCurrentItem() != i) {
            try {
                omaVar.x(i, false);
            } catch (Throwable th) {
                tk4.g(th, true);
                omaVar.getAdapter().g();
                omaVar.x(i, false);
            }
        }
        lwb lwbVar = this.R;
        if (lwbVar.R0 == null || (hwbVar = lwbVar.x0) == null) {
            return;
        }
        if (i < 10) {
            hwbVar.h(false);
        } else if (i >= this.I.size() - 10) {
            lwbVar.x0.h(true);
        }
    }
}
