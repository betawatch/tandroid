// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cgc extends si9 {
    public final /* synthetic */ qgc a;

    public cgc(qgc qgcVar) {
        this.a = qgcVar;
    }

    @Override // si9
    public final void a(RecyclerView recyclerView, int i) {
        qgc qgcVar = this.a;
        bgc bgcVar = qgcVar.C1;
        if (i == 0) {
            qgcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (qgcVar.C0(false) <= 0.0f || qgcVar.C0(false) >= bm.M(96.0f) || !bgcVar.canScrollVertically(1) || !qgcVar.F0()) {
            return;
        }
        qgcVar.B1 = true;
        bgcVar.C0(0, (int) qgcVar.C0(false), null);
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qgc qgcVar = this.a;
        qgcVar.b.invalidate();
        boolean canScrollVertically = qgcVar.C1.canScrollVertically(1);
        View view = qgcVar.G1;
        Boolean bool = qgcVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            qgcVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            vu8.u(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), a73.h, 320L);
        }
    }
}
