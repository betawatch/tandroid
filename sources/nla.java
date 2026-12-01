// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class nla extends ic9 {
    public final /* synthetic */ gla a;
    public final /* synthetic */ foa b;

    public nla(foa foaVar, gla glaVar) {
        this.b = foaVar;
        this.a = glaVar;
    }

    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        gla glaVar = this.a;
        if (glaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            hla hlaVar = glaVar.x;
            hlaVar.z1();
            if (S <= hlaVar.U) {
                rect.top = 0;
            } else {
                rect.top = gl.M(2.0f);
            }
            rect.right = glaVar.x.C1(S) ? 0 : gl.M(2.0f);
            return;
        }
        if (!(view instanceof joa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        joa joaVar = (joa) view;
        glaVar.h.getClass();
        int S2 = RecyclerView.S(joaVar);
        int i = glaVar.x.J;
        joaVar.b0 = S2 < i;
        int i2 = S2 % i;
        joaVar.W = i2 == 0;
        joaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
