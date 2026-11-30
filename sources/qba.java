// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qba extends kb9 {
    public final /* synthetic */ lx1 a;

    public qba(lx1 lx1Var) {
        this.a = lx1Var;
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lx1 lx1Var = this.a;
        View view = lx1Var.u;
        boolean z = lx1Var.w.H0() != 0;
        Boolean bool = lx1Var.x;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            lx1Var.x = Boolean.valueOf(z);
        }
    }
}
