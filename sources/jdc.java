// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jdc extends ug9 {
    public final /* synthetic */ xdc a;

    public jdc(xdc xdcVar) {
        this.a = xdcVar;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, int i) {
        xdc xdcVar = this.a;
        idc idcVar = xdcVar.C1;
        if (i == 0) {
            xdcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (xdcVar.B0(false) <= 0.0f || xdcVar.B0(false) >= bm.M(96.0f) || !idcVar.canScrollVertically(1) || !xdcVar.E0()) {
            return;
        }
        xdcVar.B1 = true;
        idcVar.B0(0, (int) xdcVar.B0(false), null);
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xdc xdcVar = this.a;
        xdcVar.b.invalidate();
        boolean canScrollVertically = xdcVar.C1.canScrollVertically(1);
        View view = xdcVar.G1;
        Boolean bool = xdcVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            xdcVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            ct8.u(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), f73.h, 320L);
        }
    }
}
