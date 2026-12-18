// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dmc extends sn9 {
    public final /* synthetic */ rmc a;

    public dmc(rmc rmcVar) {
        this.a = rmcVar;
    }

    @Override // sn9
    public final void a(RecyclerView recyclerView, int i) {
        rmc rmcVar = this.a;
        cmc cmcVar = rmcVar.F1;
        if (i == 0) {
            rmcVar.E1 = false;
        } else if (i != 2) {
            return;
        }
        if (rmcVar.B0(false) <= 0.0f || rmcVar.B0(false) >= cm.M(96.0f) || !cmcVar.canScrollVertically(1) || !rmcVar.E0()) {
            return;
        }
        rmcVar.E1 = true;
        cmcVar.C0(0, (int) rmcVar.B0(false), null);
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        rmc rmcVar = this.a;
        rmcVar.b.invalidate();
        boolean canScrollVertically = rmcVar.F1.canScrollVertically(1);
        View view = rmcVar.J1;
        Boolean bool = rmcVar.P1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            rmcVar.P1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            wz8.u(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), i83.h, 320L);
        }
    }
}
