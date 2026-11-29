// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qaa extends na9 {
    public final /* synthetic */ jy1 a;

    public qaa(jy1 jy1Var) {
        this.a = jy1Var;
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jy1 jy1Var = this.a;
        View view = jy1Var.u;
        boolean z = jy1Var.w.H0() != 0;
        Boolean bool = jy1Var.x;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            jy1Var.x = Boolean.valueOf(z);
        }
    }
}
