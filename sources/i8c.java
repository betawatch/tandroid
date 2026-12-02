// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class i8c extends pc9 {
    public final /* synthetic */ w8c a;

    public i8c(w8c w8cVar) {
        this.a = w8cVar;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        w8c w8cVar = this.a;
        h8c h8cVar = w8cVar.C1;
        if (i == 0) {
            w8cVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (w8cVar.A0(false) <= 0.0f || w8cVar.A0(false) >= gl.M(96.0f) || !h8cVar.canScrollVertically(1) || !w8cVar.D0()) {
            return;
        }
        w8cVar.B1 = true;
        h8cVar.A0(0, (int) w8cVar.A0(false), null);
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        w8c w8cVar = this.a;
        w8cVar.b.invalidate();
        boolean canScrollVertically = w8cVar.C1.canScrollVertically(1);
        View view = w8cVar.G1;
        Boolean bool = w8cVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            w8cVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            zo8.t(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), q53.h, 320L);
        }
    }
}
