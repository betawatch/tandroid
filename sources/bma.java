// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bma extends yc9 {
    public final /* synthetic */ ula a;
    public final /* synthetic */ toa b;

    public bma(toa toaVar, ula ulaVar) {
        this.b = toaVar;
        this.a = ulaVar;
    }

    @Override // yc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        ula ulaVar = this.a;
        if (ulaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            vla vlaVar = ulaVar.x;
            vlaVar.z1();
            if (S <= vlaVar.U) {
                rect.top = 0;
            } else {
                rect.top = ol.M(2.0f);
            }
            rect.right = ulaVar.x.C1(S) ? 0 : ol.M(2.0f);
            return;
        }
        if (!(view instanceof xoa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        xoa xoaVar = (xoa) view;
        ulaVar.h.getClass();
        int S2 = RecyclerView.S(xoaVar);
        int i = ulaVar.x.J;
        xoaVar.b0 = S2 < i;
        int i2 = S2 % i;
        xoaVar.W = i2 == 0;
        xoaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
