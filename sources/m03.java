// default package

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class m03 extends zc9 {
    public final x45 a = new x45(2);
    public final /* synthetic */ stb b;
    public final /* synthetic */ o03 c;

    public m03(o03 o03Var, stb stbVar) {
        this.c = o03Var;
        this.b = stbVar;
    }

    @Override // zc9
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        o03 o03Var = this.c;
        int max = Math.max(0, ol.M(80.0f) + ((int) o03Var.X1.getTranslationY()) + ((int) o03Var.O1.f));
        int v0 = xtb.v0(xtb.h5, this.b);
        x45 x45Var = this.a;
        x45Var.b(v0);
        x45Var.setBounds(0, max, recyclerView.getWidth(), ol.M(8.0f) + max);
        x45Var.draw(canvas);
        o03Var.T0();
        o03Var.U0();
    }
}
