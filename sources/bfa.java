// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bfa extends ue9 {
    public final /* synthetic */ py1 a;

    public bfa(py1 py1Var) {
        this.a = py1Var;
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        py1 py1Var = this.a;
        View view = py1Var.v;
        boolean z = py1Var.x.H0() != 0;
        Boolean bool = py1Var.y;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            py1Var.y = Boolean.valueOf(z);
        }
    }
}
