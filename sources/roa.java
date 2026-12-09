// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class roa extends sf9 {
    public final /* synthetic */ loa a;

    public roa(loa loaVar) {
        this.a = loaVar;
    }

    @Override // sf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        if (!(view instanceof ora)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        ora oraVar = (ora) view;
        loa loaVar = this.a;
        loaVar.n.getClass();
        int S = RecyclerView.S(oraVar);
        int i = loaVar.r.J;
        oraVar.b0 = S < i;
        int i2 = S % i;
        oraVar.W = i2 == 0;
        oraVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
