// default package

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m03 extends yc9 {
    public final w45 a = new w45(2);
    public final /* synthetic */ rtb b;
    public final /* synthetic */ o03 c;

    public m03(o03 o03Var, rtb rtbVar) {
        this.c = o03Var;
        this.b = rtbVar;
    }

    @Override // yc9
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        o03 o03Var = this.c;
        int max = Math.max(0, ol.M(80.0f) + ((int) o03Var.X1.getTranslationY()) + ((int) o03Var.O1.f));
        int v0 = wtb.v0(wtb.h5, this.b);
        w45 w45Var = this.a;
        w45Var.b(v0);
        w45Var.setBounds(0, max, recyclerView.getWidth(), ol.M(8.0f) + max);
        w45Var.draw(canvas);
        o03Var.T0();
        o03Var.U0();
    }
}
