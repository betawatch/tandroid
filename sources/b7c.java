// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b7c extends kb9 {
    public final /* synthetic */ p7c a;

    public b7c(p7c p7cVar) {
        this.a = p7cVar;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        p7c p7cVar = this.a;
        a7c a7cVar = p7cVar.G1;
        if (i == 0) {
            p7cVar.F1 = false;
        } else if (i != 2) {
            return;
        }
        if (p7cVar.G0(false) <= 0.0f || p7cVar.G0(false) >= hl.M(96.0f) || !a7cVar.canScrollVertically(1) || !p7cVar.J0()) {
            return;
        }
        p7cVar.F1 = true;
        a7cVar.z0(0, (int) p7cVar.G0(false), null);
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        p7c p7cVar = this.a;
        p7cVar.b.invalidate();
        boolean canScrollVertically = p7cVar.G1.canScrollVertically(1);
        View view = p7cVar.K1;
        Boolean bool = p7cVar.Q1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            p7cVar.Q1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            tn8.t(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), v43.h, 320L);
        }
    }
}
