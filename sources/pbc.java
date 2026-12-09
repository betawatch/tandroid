// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pbc extends yf9 {
    public final /* synthetic */ dcc a;

    public pbc(dcc dccVar) {
        this.a = dccVar;
    }

    @Override // yf9
    public final void a(RecyclerView recyclerView, int i) {
        dcc dccVar = this.a;
        obc obcVar = dccVar.C1;
        if (i == 0) {
            dccVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (dccVar.B0(false) <= 0.0f || dccVar.B0(false) >= bm.M(96.0f) || !obcVar.canScrollVertically(1) || !dccVar.E0()) {
            return;
        }
        dccVar.B1 = true;
        obcVar.A0(0, (int) dccVar.B0(false), null);
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dcc dccVar = this.a;
        dccVar.b.invalidate();
        boolean canScrollVertically = dccVar.C1.canScrollVertically(1);
        View view = dccVar.G1;
        Boolean bool = dccVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            dccVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            js8.t(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), t63.h, 320L);
        }
    }
}
