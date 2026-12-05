// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class taa extends z9a {
    public final /* synthetic */ ujb O;
    public final /* synthetic */ zaa P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public taa(zaa zaaVar, ujb ujbVar, Context context) {
        super(context);
        this.P = zaaVar;
        this.O = ujbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new x9a(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, mo2.o(-16777216, rt7.p2)});
    }

    @Override // z9a
    public final void b(int i) {
        qjb qjbVar;
        zaa zaaVar = this.P;
        uaa uaaVar = zaaVar.F;
        if (zaaVar.x) {
            return;
        }
        if (uaaVar.getCurrentItem() != i) {
            try {
                uaaVar.x(i, false);
            } catch (Throwable th) {
                ef4.g(th, true);
                uaaVar.getAdapter().g();
                uaaVar.x(i, false);
            }
        }
        ujb ujbVar = this.O;
        if (ujbVar.O0 == null || (qjbVar = ujbVar.u0) == null) {
            return;
        }
        if (i < 10) {
            qjbVar.i(false);
        } else if (i >= this.F.size() - 10) {
            ujbVar.u0.i(true);
        }
    }
}
