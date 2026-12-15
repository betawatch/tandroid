// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ldc extends vg9 {
    public final /* synthetic */ zdc a;

    public ldc(zdc zdcVar) {
        this.a = zdcVar;
    }

    @Override // vg9
    public final void a(RecyclerView recyclerView, int i) {
        zdc zdcVar = this.a;
        kdc kdcVar = zdcVar.C1;
        if (i == 0) {
            zdcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (zdcVar.B0(false) <= 0.0f || zdcVar.B0(false) >= bm.M(96.0f) || !kdcVar.canScrollVertically(1) || !zdcVar.E0()) {
            return;
        }
        zdcVar.B1 = true;
        kdcVar.B0(0, (int) zdcVar.B0(false), null);
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        zdc zdcVar = this.a;
        zdcVar.b.invalidate();
        boolean canScrollVertically = zdcVar.C1.canScrollVertically(1);
        View view = zdcVar.G1;
        Boolean bool = zdcVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            zdcVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            dt8.u(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), f73.h, 320L);
        }
    }
}
