// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hka extends db9 {
    public final /* synthetic */ aka a;
    public final /* synthetic */ yma b;

    public hka(yma ymaVar, aka akaVar) {
        this.b = ymaVar;
        this.a = akaVar;
    }

    @Override // db9
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        aka akaVar = this.a;
        if (akaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            bka bkaVar = akaVar.x;
            bkaVar.z1();
            if (S <= bkaVar.U) {
                rect.top = 0;
            } else {
                rect.top = hl.M(2.0f);
            }
            rect.right = akaVar.x.C1(S) ? 0 : hl.M(2.0f);
            return;
        }
        if (!(view instanceof cna)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        cna cnaVar = (cna) view;
        akaVar.h.getClass();
        int S2 = RecyclerView.S(cnaVar);
        int i = akaVar.x.J;
        cnaVar.b0 = S2 < i;
        int i2 = S2 % i;
        cnaVar.W = i2 == 0;
        cnaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
