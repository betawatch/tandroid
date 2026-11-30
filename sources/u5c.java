// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u5c extends da9 {
    public final /* synthetic */ i6c a;

    public u5c(i6c i6cVar) {
        this.a = i6cVar;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        i6c i6cVar = this.a;
        t5c t5cVar = i6cVar.G1;
        if (i == 0) {
            i6cVar.F1 = false;
        } else if (i != 2) {
            return;
        }
        if (i6cVar.G0(false) <= 0.0f || i6cVar.G0(false) >= gl.M(96.0f) || !t5cVar.canScrollVertically(1) || !i6cVar.J0()) {
            return;
        }
        i6cVar.F1 = true;
        t5cVar.z0(0, (int) i6cVar.G0(false), null);
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i6c i6cVar = this.a;
        i6cVar.b.invalidate();
        boolean canScrollVertically = i6cVar.G1.canScrollVertically(1);
        View view = i6cVar.K1;
        Boolean bool = i6cVar.Q1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            i6cVar.Q1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            km8.t(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), t43.h, 320L);
        }
    }
}
