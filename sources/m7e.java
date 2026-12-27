// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m7e extends fp9 {
    public final /* synthetic */ a8e a;

    public m7e(a8e a8eVar) {
        this.a = a8eVar;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        a8e a8eVar = this.a;
        l7e l7eVar = a8eVar.F1;
        if (i == 0) {
            a8eVar.E1 = false;
        } else if (i != 2) {
            return;
        }
        if (a8eVar.C0(false) <= 0.0f || a8eVar.C0(false) >= an.M(96.0f) || !l7eVar.canScrollVertically(1) || !a8eVar.F0()) {
            return;
        }
        a8eVar.E1 = true;
        l7eVar.C0(0, (int) a8eVar.C0(false), null);
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a8e a8eVar = this.a;
        a8eVar.b.invalidate();
        boolean canScrollVertically = a8eVar.F1.canScrollVertically(1);
        View view = a8eVar.J1;
        Boolean bool = a8eVar.P1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            a8eVar.P1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            g19.u(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), d93.h, 320L);
        }
    }
}
