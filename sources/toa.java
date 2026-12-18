// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class toa extends sn9 {
    public final /* synthetic */ oz1 a;

    public toa(oz1 oz1Var) {
        this.a = oz1Var;
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        oz1 oz1Var = this.a;
        View view = oz1Var.v;
        boolean z = oz1Var.x.H0() != 0;
        Boolean bool = oz1Var.y;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            oz1Var.y = Boolean.valueOf(z);
        }
    }
}
