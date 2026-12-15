// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class upa extends lg9 {
    public final /* synthetic */ npa a;
    public final /* synthetic */ nsa b;

    public upa(nsa nsaVar, npa npaVar) {
        this.b = nsaVar;
        this.a = npaVar;
    }

    @Override // lg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        npa npaVar = this.a;
        if (npaVar.h.getAdapter() == this.b.R) {
            int T = RecyclerView.T(view);
            rect.left = 0;
            rect.bottom = 0;
            opa opaVar = npaVar.x;
            opaVar.z1();
            if (T <= opaVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            rect.right = npaVar.x.C1(T) ? 0 : bm.M(2.0f);
            return;
        }
        if (!(view instanceof qsa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        qsa qsaVar = (qsa) view;
        npaVar.h.getClass();
        int T2 = RecyclerView.T(qsaVar);
        int i = npaVar.x.J;
        qsaVar.b0 = T2 < i;
        int i2 = T2 % i;
        qsaVar.W = i2 == 0;
        qsaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
