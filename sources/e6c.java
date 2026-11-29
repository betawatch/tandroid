// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e6c extends na9 {
    public final /* synthetic */ s6c a;

    public e6c(s6c s6cVar) {
        this.a = s6cVar;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        s6c s6cVar = this.a;
        d6c d6cVar = s6cVar.G1;
        if (i == 0) {
            s6cVar.F1 = false;
        } else if (i != 2) {
            return;
        }
        if (s6cVar.G0(false) <= 0.0f || s6cVar.G0(false) >= hm.L(96.0f) || !d6cVar.canScrollVertically(1) || !s6cVar.J0()) {
            return;
        }
        s6cVar.F1 = true;
        d6cVar.y0(0, (int) s6cVar.G0(false), null);
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        s6c s6cVar = this.a;
        s6cVar.b.invalidate();
        boolean canScrollVertically = s6cVar.G1.canScrollVertically(1);
        View view = s6cVar.K1;
        Boolean bool = s6cVar.Q1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            s6cVar.Q1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            um8.t(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), r53.h, 320L);
        }
    }
}
