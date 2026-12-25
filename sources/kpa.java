// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kpa extends lo9 {
    public final /* synthetic */ k02 a;

    public kpa(k02 k02Var) {
        this.a = k02Var;
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        k02 k02Var = this.a;
        View view = k02Var.v;
        boolean z = k02Var.x.H0() != 0;
        Boolean bool = k02Var.y;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            k02Var.y = Boolean.valueOf(z);
        }
    }
}
