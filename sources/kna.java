// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kna extends ee9 {
    public final /* synthetic */ ena a;

    public kna(ena enaVar) {
        this.a = enaVar;
    }

    @Override // ee9
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        if (!(view instanceof fqa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        fqa fqaVar = (fqa) view;
        ena enaVar = this.a;
        enaVar.n.getClass();
        int S = RecyclerView.S(fqaVar);
        int i = enaVar.r.J;
        fqaVar.b0 = S < i;
        int i2 = S % i;
        fqaVar.W = i2 == 0;
        fqaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
