// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class cma extends zc9 {
    public final /* synthetic */ wla a;

    public cma(wla wlaVar) {
        this.a = wlaVar;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        if (!(view instanceof yoa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        yoa yoaVar = (yoa) view;
        wla wlaVar = this.a;
        wlaVar.n.getClass();
        int S = RecyclerView.S(yoaVar);
        int i = wlaVar.r.J;
        yoaVar.b0 = S < i;
        int i2 = S % i;
        yoaVar.W = i2 == 0;
        yoaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
