// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class aqa extends rg9 {
    public final /* synthetic */ tpa a;
    public final /* synthetic */ tsa b;

    public aqa(tsa tsaVar, tpa tpaVar) {
        this.b = tsaVar;
        this.a = tpaVar;
    }

    @Override // rg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        tpa tpaVar = this.a;
        if (tpaVar.h.getAdapter() == this.b.R) {
            int T = RecyclerView.T(view);
            rect.left = 0;
            rect.bottom = 0;
            upa upaVar = tpaVar.x;
            upaVar.z1();
            if (T <= upaVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            rect.right = tpaVar.x.C1(T) ? 0 : bm.M(2.0f);
            return;
        }
        if (!(view instanceof wsa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        wsa wsaVar = (wsa) view;
        tpaVar.h.getClass();
        int T2 = RecyclerView.T(wsaVar);
        int i = tpaVar.x.J;
        wsaVar.b0 = T2 < i;
        int i2 = T2 % i;
        wsaVar.W = i2 == 0;
        wsaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
