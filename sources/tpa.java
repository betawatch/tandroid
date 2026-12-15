// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tpa extends lg9 {
    public final /* synthetic */ npa a;

    public tpa(npa npaVar) {
        this.a = npaVar;
    }

    @Override // lg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        if (!(view instanceof qsa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        qsa qsaVar = (qsa) view;
        npa npaVar = this.a;
        npaVar.n.getClass();
        int T = RecyclerView.T(qsaVar);
        int i = npaVar.r.J;
        qsaVar.b0 = T < i;
        int i2 = T % i;
        qsaVar.W = i2 == 0;
        qsaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
