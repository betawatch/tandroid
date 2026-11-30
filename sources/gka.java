// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gka extends db9 {
    public final /* synthetic */ aka a;

    public gka(aka akaVar) {
        this.a = akaVar;
    }

    @Override // db9
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        if (!(view instanceof cna)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        cna cnaVar = (cna) view;
        aka akaVar = this.a;
        akaVar.n.getClass();
        int S = RecyclerView.S(cnaVar);
        int i = akaVar.r.J;
        cnaVar.b0 = S < i;
        int i2 = S % i;
        cnaVar.W = i2 == 0;
        cnaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
