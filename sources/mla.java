// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mla extends hc9 {
    public final /* synthetic */ gla a;

    public mla(gla glaVar) {
        this.a = glaVar;
    }

    @Override // hc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        if (!(view instanceof ioa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        ioa ioaVar = (ioa) view;
        gla glaVar = this.a;
        glaVar.n.getClass();
        int S = RecyclerView.S(ioaVar);
        int i = glaVar.r.J;
        ioaVar.b0 = S < i;
        int i2 = S % i;
        ioaVar.W = i2 == 0;
        ioaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
