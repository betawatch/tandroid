// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class jda extends fd9 {
    public final /* synthetic */ ly1 a;

    public jda(ly1 ly1Var) {
        this.a = ly1Var;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ly1 ly1Var = this.a;
        View view = ly1Var.u;
        boolean z = ly1Var.w.H0() != 0;
        Boolean bool = ly1Var.x;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            ly1Var.x = Boolean.valueOf(z);
        }
    }
}
