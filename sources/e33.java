// default package

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e33 extends ao9 {
    public final bd5 a = new bd5(2);
    public final /* synthetic */ bqd b;
    public final /* synthetic */ g33 c;

    public e33(g33 g33Var, bqd bqdVar) {
        this.c = g33Var;
        this.b = bqdVar;
    }

    @Override // ao9
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        g33 g33Var = this.c;
        int max = Math.max(0, an.M(80.0f) + ((int) g33Var.a2.getTranslationY()) + ((int) g33Var.R1.f));
        int u0 = fqd.u0(fqd.b5, this.b);
        bd5 bd5Var = this.a;
        bd5Var.b(u0);
        bd5Var.setBounds(0, max, recyclerView.getWidth(), an.M(8.0f) + max);
        bd5Var.draw(canvas);
        g33Var.U0();
        g33Var.V0();
    }
}
