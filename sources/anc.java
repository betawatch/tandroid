// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class anc extends lo9 {
    public final /* synthetic */ onc a;

    public anc(onc oncVar) {
        this.a = oncVar;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        onc oncVar = this.a;
        zmc zmcVar = oncVar.F1;
        if (i == 0) {
            oncVar.E1 = false;
        } else if (i != 2) {
            return;
        }
        if (oncVar.C0(false) <= 0.0f || oncVar.C0(false) >= cn.M(96.0f) || !zmcVar.canScrollVertically(1) || !oncVar.F0()) {
            return;
        }
        oncVar.E1 = true;
        zmcVar.C0(0, (int) oncVar.C0(false), null);
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        onc oncVar = this.a;
        oncVar.b.invalidate();
        boolean canScrollVertically = oncVar.F1.canScrollVertically(1);
        View view = oncVar.J1;
        Boolean bool = oncVar.P1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            oncVar.P1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            k09.u(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), k93.h, 320L);
        }
    }
}
