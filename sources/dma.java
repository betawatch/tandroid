// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dma extends zc9 {
    public final /* synthetic */ wla a;
    public final /* synthetic */ uoa b;

    public dma(uoa uoaVar, wla wlaVar) {
        this.b = uoaVar;
        this.a = wlaVar;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        wla wlaVar = this.a;
        if (wlaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            xla xlaVar = wlaVar.x;
            xlaVar.z1();
            if (S <= xlaVar.U) {
                rect.top = 0;
            } else {
                rect.top = pl.M(2.0f);
            }
            rect.right = wlaVar.x.C1(S) ? 0 : pl.M(2.0f);
            return;
        }
        if (!(view instanceof yoa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        yoa yoaVar = (yoa) view;
        wlaVar.h.getClass();
        int S2 = RecyclerView.S(yoaVar);
        int i = wlaVar.x.J;
        yoaVar.b0 = S2 < i;
        int i2 = S2 % i;
        yoaVar.W = i2 == 0;
        yoaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
