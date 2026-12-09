// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class soa extends sf9 {
    public final /* synthetic */ loa a;
    public final /* synthetic */ kra b;

    public soa(kra kraVar, loa loaVar) {
        this.b = kraVar;
        this.a = loaVar;
    }

    @Override // sf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        loa loaVar = this.a;
        if (loaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            moa moaVar = loaVar.x;
            moaVar.z1();
            if (S <= moaVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            rect.right = loaVar.x.C1(S) ? 0 : bm.M(2.0f);
            return;
        }
        if (!(view instanceof ora)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        ora oraVar = (ora) view;
        loaVar.h.getClass();
        int S2 = RecyclerView.S(oraVar);
        int i = loaVar.x.J;
        oraVar.b0 = S2 < i;
        int i2 = S2 % i;
        oraVar.W = i2 == 0;
        oraVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
