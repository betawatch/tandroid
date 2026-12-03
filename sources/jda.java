// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jda extends fd9 {
    public final /* synthetic */ ky1 a;

    public jda(ky1 ky1Var) {
        this.a = ky1Var;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ky1 ky1Var = this.a;
        View view = ky1Var.u;
        boolean z = ky1Var.w.H0() != 0;
        Boolean bool = ky1Var.x;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            ky1Var.x = Boolean.valueOf(z);
        }
    }
}
