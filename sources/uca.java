// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class uca extends pc9 {
    public final /* synthetic */ xx1 a;

    public uca(xx1 xx1Var) {
        this.a = xx1Var;
    }

    @Override // pc9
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
