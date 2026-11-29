// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ija extends ga9 {
    public final /* synthetic */ bja a;
    public final /* synthetic */ zla b;

    public ija(zla zlaVar, bja bjaVar) {
        this.b = zlaVar;
        this.a = bjaVar;
    }

    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        bja bjaVar = this.a;
        if (bjaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            cja cjaVar = bjaVar.x;
            cjaVar.z1();
            if (S <= cjaVar.U) {
                rect.top = 0;
            } else {
                rect.top = hm.L(2.0f);
            }
            rect.right = bjaVar.x.C1(S) ? 0 : hm.L(2.0f);
            return;
        }
        if (!(view instanceof dma)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        dma dmaVar = (dma) view;
        bjaVar.h.getClass();
        int S2 = RecyclerView.S(dmaVar);
        int i = bjaVar.x.J;
        dmaVar.b0 = S2 < i;
        int i2 = S2 % i;
        dmaVar.W = i2 == 0;
        dmaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
