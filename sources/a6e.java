// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a6e extends go9 {
    public final /* synthetic */ o6e a;

    public a6e(o6e o6eVar) {
        this.a = o6eVar;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        o6e o6eVar = this.a;
        z5e z5eVar = o6eVar.F1;
        if (i == 0) {
            o6eVar.E1 = false;
        } else if (i != 2) {
            return;
        }
        if (o6eVar.C0(false) <= 0.0f || o6eVar.C0(false) >= an.M(96.0f) || !z5eVar.canScrollVertically(1) || !o6eVar.F0()) {
            return;
        }
        o6eVar.E1 = true;
        z5eVar.C0(0, (int) o6eVar.C0(false), null);
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        o6e o6eVar = this.a;
        o6eVar.b.invalidate();
        boolean canScrollVertically = o6eVar.F1.canScrollVertically(1);
        View view = o6eVar.J1;
        Boolean bool = o6eVar.P1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            o6eVar.P1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            g09.u(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), c93.h, 320L);
        }
    }
}
