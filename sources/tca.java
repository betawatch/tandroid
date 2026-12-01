// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tca extends oc9 {
    public final /* synthetic */ xx1 a;

    public tca(xx1 xx1Var) {
        this.a = xx1Var;
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xx1 xx1Var = this.a;
        View view = xx1Var.u;
        boolean z = xx1Var.w.H0() != 0;
        Boolean bool = xx1Var.x;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            xx1Var.x = Boolean.valueOf(z);
        }
    }
}
