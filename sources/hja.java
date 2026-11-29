// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hja extends ga9 {
    public final /* synthetic */ bja a;

    public hja(bja bjaVar) {
        this.a = bjaVar;
    }

    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        if (!(view instanceof dma)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        dma dmaVar = (dma) view;
        bja bjaVar = this.a;
        bjaVar.n.getClass();
        int S = RecyclerView.S(dmaVar);
        int i = bjaVar.r.J;
        dmaVar.b0 = S < i;
        int i2 = S % i;
        dmaVar.W = i2 == 0;
        dmaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
