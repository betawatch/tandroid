// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kqa extends lp9 {
    public final /* synthetic */ m02 a;

    public kqa(m02 m02Var) {
        this.a = m02Var;
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        m02 m02Var = this.a;
        View view = m02Var.v;
        boolean z = m02Var.x.H0() != 0;
        Boolean bool = m02Var.y;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            m02Var.y = Boolean.valueOf(z);
        }
    }
}
