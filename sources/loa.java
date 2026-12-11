// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class loa extends jf9 {
    public final /* synthetic */ eoa a;
    public final /* synthetic */ era b;

    public loa(era eraVar, eoa eoaVar) {
        this.b = eraVar;
        this.a = eoaVar;
    }

    @Override // jf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        eoa eoaVar = this.a;
        if (eoaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            foa foaVar = eoaVar.x;
            foaVar.z1();
            if (S <= foaVar.U) {
                rect.top = 0;
            } else {
                rect.top = am.M(2.0f);
            }
            rect.right = eoaVar.x.C1(S) ? 0 : am.M(2.0f);
            return;
        }
        if (!(view instanceof hra)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        hra hraVar = (hra) view;
        eoaVar.h.getClass();
        int S2 = RecyclerView.S(hraVar);
        int i = eoaVar.x.J;
        hraVar.b0 = S2 < i;
        int i2 = S2 % i;
        hraVar.W = i2 == 0;
        hraVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
