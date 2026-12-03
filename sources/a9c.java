// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a9c extends ed9 {
    public final /* synthetic */ o9c a;

    public a9c(o9c o9cVar) {
        this.a = o9cVar;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        o9c o9cVar = this.a;
        z8c z8cVar = o9cVar.C1;
        if (i == 0) {
            o9cVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (o9cVar.A0(false) <= 0.0f || o9cVar.A0(false) >= ol.M(96.0f) || !z8cVar.canScrollVertically(1) || !o9cVar.D0()) {
            return;
        }
        o9cVar.B1 = true;
        z8cVar.A0(0, (int) o9cVar.A0(false), null);
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        o9c o9cVar = this.a;
        o9cVar.b.invalidate();
        boolean canScrollVertically = o9cVar.C1.canScrollVertically(1);
        View view = o9cVar.G1;
        Boolean bool = o9cVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            o9cVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            np8.t(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), j63.h, 320L);
        }
    }
}
