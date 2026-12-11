// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ofa extends pf9 {
    public final /* synthetic */ qy1 a;

    public ofa(qy1 qy1Var) {
        this.a = qy1Var;
    }

    @Override // pf9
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
