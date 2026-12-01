// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g8c extends oc9 {
    public final /* synthetic */ u8c a;

    public g8c(u8c u8cVar) {
        this.a = u8cVar;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        u8c u8cVar = this.a;
        f8c f8cVar = u8cVar.C1;
        if (i == 0) {
            u8cVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (u8cVar.A0(false) <= 0.0f || u8cVar.A0(false) >= gl.M(96.0f) || !f8cVar.canScrollVertically(1) || !u8cVar.D0()) {
            return;
        }
        u8cVar.B1 = true;
        f8cVar.A0(0, (int) u8cVar.A0(false), null);
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        u8c u8cVar = this.a;
        u8cVar.b.invalidate();
        boolean canScrollVertically = u8cVar.C1.canScrollVertically(1);
        View view = u8cVar.G1;
        Boolean bool = u8cVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            u8cVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            yo8.t(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), q53.h, 320L);
        }
    }
}
