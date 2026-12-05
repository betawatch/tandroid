// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qea extends ke9 {
    public final /* synthetic */ ky1 a;

    public qea(ky1 ky1Var) {
        this.a = ky1Var;
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ky1 ky1Var = this.a;
        View view = ky1Var.v;
        boolean z = ky1Var.x.H0() != 0;
        Boolean bool = ky1Var.y;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            ky1Var.y = Boolean.valueOf(z);
        }
    }
}
