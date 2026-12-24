// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hoc extends lp9 {
    public final /* synthetic */ voc a;

    public hoc(voc vocVar) {
        this.a = vocVar;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        voc vocVar = this.a;
        goc gocVar = vocVar.F1;
        if (i == 0) {
            vocVar.E1 = false;
        } else if (i != 2) {
            return;
        }
        if (vocVar.C0(false) <= 0.0f || vocVar.C0(false) >= cn.M(96.0f) || !gocVar.canScrollVertically(1) || !vocVar.F0()) {
            return;
        }
        vocVar.E1 = true;
        gocVar.C0(0, (int) vocVar.C0(false), null);
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        voc vocVar = this.a;
        vocVar.b.invalidate();
        boolean canScrollVertically = vocVar.F1.canScrollVertically(1);
        View view = vocVar.J1;
        Boolean bool = vocVar.P1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            vocVar.P1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            j19.u(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), m93.h, 320L);
        }
    }
}
