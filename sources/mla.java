// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class mla extends ic9 {
    public final /* synthetic */ gla a;

    public mla(gla glaVar) {
        this.a = glaVar;
    }

    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        if (!(view instanceof joa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        joa joaVar = (joa) view;
        gla glaVar = this.a;
        glaVar.n.getClass();
        int S = RecyclerView.S(joaVar);
        int i = glaVar.r.J;
        joaVar.b0 = S < i;
        int i2 = S % i;
        joaVar.W = i2 == 0;
        joaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
