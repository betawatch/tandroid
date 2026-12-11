// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jbc extends pf9 {
    public final /* synthetic */ xbc a;

    public jbc(xbc xbcVar) {
        this.a = xbcVar;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        xbc xbcVar = this.a;
        ibc ibcVar = xbcVar.C1;
        if (i == 0) {
            xbcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (xbcVar.B0(false) <= 0.0f || xbcVar.B0(false) >= am.M(96.0f) || !ibcVar.canScrollVertically(1) || !xbcVar.E0()) {
            return;
        }
        xbcVar.B1 = true;
        ibcVar.A0(0, (int) xbcVar.B0(false), null);
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xbc xbcVar = this.a;
        xbcVar.b.invalidate();
        boolean canScrollVertically = xbcVar.C1.canScrollVertically(1);
        View view = xbcVar.G1;
        Boolean bool = xbcVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            xbcVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            zr8.t(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), r63.h, 320L);
        }
    }
}
