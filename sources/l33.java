// default package

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l33 extends fo9 {
    public final fd5 a = new fd5(2);
    public final /* synthetic */ z6c b;
    public final /* synthetic */ n33 c;

    public l33(n33 n33Var, z6c z6cVar) {
        this.c = n33Var;
        this.b = z6cVar;
    }

    @Override // fo9
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        n33 n33Var = this.c;
        int max = Math.max(0, cn.M(80.0f) + ((int) n33Var.a2.getTranslationY()) + ((int) n33Var.R1.f));
        int u0 = d7c.u0(d7c.b5, this.b);
        fd5 fd5Var = this.a;
        fd5Var.b(u0);
        fd5Var.setBounds(0, max, recyclerView.getWidth(), cn.M(8.0f) + max);
        fd5Var.draw(canvas);
        n33Var.U0();
        n33Var.V0();
    }
}
