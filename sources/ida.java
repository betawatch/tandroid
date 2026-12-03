// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ida extends ed9 {
    public final /* synthetic */ ky1 a;

    public ida(ky1 ky1Var) {
        this.a = ky1Var;
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ky1 ky1Var = this.a;
        View view = ky1Var.u;
        boolean z = ky1Var.w.H0() != 0;
        Boolean bool = ky1Var.x;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            ky1Var.x = Boolean.valueOf(z);
        }
    }
}
