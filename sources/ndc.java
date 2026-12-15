// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ndc extends xg9 {
    public final /* synthetic */ bec a;

    public ndc(bec becVar) {
        this.a = becVar;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        bec becVar = this.a;
        mdc mdcVar = becVar.C1;
        if (i == 0) {
            becVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (becVar.B0(false) <= 0.0f || becVar.B0(false) >= bm.M(96.0f) || !mdcVar.canScrollVertically(1) || !becVar.E0()) {
            return;
        }
        becVar.B1 = true;
        mdcVar.B0(0, (int) becVar.B0(false), null);
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bec becVar = this.a;
        becVar.b.invalidate();
        boolean canScrollVertically = becVar.C1.canScrollVertically(1);
        View view = becVar.G1;
        Boolean bool = becVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            becVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            ft8.u(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), f73.h, 320L);
        }
    }
}
