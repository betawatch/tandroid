// default package

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f33 extends zo9 {
    public final cd5 a = new cd5(2);
    public final /* synthetic */ krd b;
    public final /* synthetic */ h33 c;

    public f33(h33 h33Var, krd krdVar) {
        this.c = h33Var;
        this.b = krdVar;
    }

    @Override // zo9
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        h33 h33Var = this.c;
        int max = Math.max(0, an.M(80.0f) + ((int) h33Var.a2.getTranslationY()) + ((int) h33Var.R1.f));
        int u0 = ord.u0(ord.b5, this.b);
        cd5 cd5Var = this.a;
        cd5Var.b(u0);
        cd5Var.setBounds(0, max, recyclerView.getWidth(), an.M(8.0f) + max);
        cd5Var.draw(canvas);
        h33Var.U0();
        h33Var.V0();
    }
}
