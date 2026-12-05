// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lna extends ee9 {
    public final /* synthetic */ ena a;
    public final /* synthetic */ bqa b;

    public lna(bqa bqaVar, ena enaVar) {
        this.b = bqaVar;
        this.a = enaVar;
    }

    @Override // ee9
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        ena enaVar = this.a;
        if (enaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            fna fnaVar = enaVar.x;
            fnaVar.z1();
            if (S <= fnaVar.U) {
                rect.top = 0;
            } else {
                rect.top = pl.M(2.0f);
            }
            rect.right = enaVar.x.C1(S) ? 0 : pl.M(2.0f);
            return;
        }
        if (!(view instanceof fqa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        fqa fqaVar = (fqa) view;
        enaVar.h.getClass();
        int S2 = RecyclerView.S(fqaVar);
        int i = enaVar.x.J;
        fqaVar.b0 = S2 < i;
        int i2 = S2 % i;
        fqaVar.W = i2 == 0;
        fqaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
