// default package

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l23 extends mn9 {
    public final zb5 a = new zb5(2);
    public final /* synthetic */ f6c b;
    public final /* synthetic */ n23 c;

    public l23(n23 n23Var, f6c f6cVar) {
        this.c = n23Var;
        this.b = f6cVar;
    }

    @Override // mn9
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        n23 n23Var = this.c;
        int max = Math.max(0, cm.M(80.0f) + ((int) n23Var.a2.getTranslationY()) + ((int) n23Var.R1.f));
        int u0 = j6c.u0(j6c.b5, this.b);
        zb5 zb5Var = this.a;
        zb5Var.b(u0);
        zb5Var.setBounds(0, max, recyclerView.getWidth(), cm.M(8.0f) + max);
        zb5Var.draw(canvas);
        n23Var.T0();
        n23Var.U0();
    }
}
