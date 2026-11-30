// default package

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class az2 extends db9 {
    public final f35 a = new f35(2);
    public final /* synthetic */ trb b;
    public final /* synthetic */ cz2 c;

    public az2(cz2 cz2Var, trb trbVar) {
        this.c = cz2Var;
        this.b = trbVar;
    }

    @Override // db9
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        cz2 cz2Var = this.c;
        int max = Math.max(0, hl.M(80.0f) + ((int) cz2Var.b2.getTranslationY()) + ((int) cz2Var.S1.f));
        int v0 = xrb.v0(xrb.h5, this.b);
        f35 f35Var = this.a;
        f35Var.b(v0);
        f35Var.setBounds(0, max, recyclerView.getWidth(), hl.M(8.0f) + max);
        f35Var.draw(canvas);
        cz2Var.Z0();
        cz2Var.a1();
    }
}
