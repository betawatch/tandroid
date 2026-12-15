// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cdc extends rg9 {
    public final /* synthetic */ qdc a;

    public cdc(qdc qdcVar) {
        this.a = qdcVar;
    }

    @Override // rg9
    public final void a(RecyclerView recyclerView, int i) {
        qdc qdcVar = this.a;
        bdc bdcVar = qdcVar.C1;
        if (i == 0) {
            qdcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (qdcVar.B0(false) <= 0.0f || qdcVar.B0(false) >= bm.M(96.0f) || !bdcVar.canScrollVertically(1) || !qdcVar.E0()) {
            return;
        }
        qdcVar.B1 = true;
        bdcVar.B0(0, (int) qdcVar.B0(false), null);
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qdc qdcVar = this.a;
        qdcVar.b.invalidate();
        boolean canScrollVertically = qdcVar.C1.canScrollVertically(1);
        View view = qdcVar.G1;
        Boolean bool = qdcVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            qdcVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            zs8.u(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), f73.h, 320L);
        }
    }
}
