// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tga extends rg9 {
    public final /* synthetic */ qy1 a;

    public tga(qy1 qy1Var) {
        this.a = qy1Var;
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qy1 qy1Var = this.a;
        View view = qy1Var.v;
        boolean z = qy1Var.x.H0() != 0;
        Boolean bool = qy1Var.y;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            qy1Var.y = Boolean.valueOf(z);
        }
    }
}
