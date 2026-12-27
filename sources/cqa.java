// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cqa extends fp9 {
    public final /* synthetic */ f02 a;

    public cqa(f02 f02Var) {
        this.a = f02Var;
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        f02 f02Var = this.a;
        View view = f02Var.v;
        boolean z = f02Var.x.H0() != 0;
        Boolean bool = f02Var.y;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            f02Var.y = Boolean.valueOf(z);
        }
    }
}
