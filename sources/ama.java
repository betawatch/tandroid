// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ama extends yc9 {
    public final /* synthetic */ ula a;

    public ama(ula ulaVar) {
        this.a = ulaVar;
    }

    @Override // yc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        if (!(view instanceof xoa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        xoa xoaVar = (xoa) view;
        ula ulaVar = this.a;
        ulaVar.n.getClass();
        int S = RecyclerView.S(xoaVar);
        int i = ulaVar.r.J;
        xoaVar.b0 = S < i;
        int i2 = S % i;
        xoaVar.W = i2 == 0;
        xoaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
