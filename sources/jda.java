// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
