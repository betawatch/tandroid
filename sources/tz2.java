// default package

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class tz2 extends ic9 {
    public final c45 a = new c45(2);
    public final /* synthetic */ atb b;
    public final /* synthetic */ vz2 c;

    public tz2(vz2 vz2Var, atb atbVar) {
        this.c = vz2Var;
        this.b = atbVar;
    }

    @Override // ic9
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        vz2 vz2Var = this.c;
        int max = Math.max(0, gl.M(80.0f) + ((int) vz2Var.X1.getTranslationY()) + ((int) vz2Var.O1.f));
        int v0 = etb.v0(etb.h5, this.b);
        c45 c45Var = this.a;
        c45Var.b(v0);
        c45Var.setBounds(0, max, recyclerView.getWidth(), gl.M(8.0f) + max);
        c45Var.draw(canvas);
        vz2Var.T0();
        vz2Var.U0();
    }
}
