// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
