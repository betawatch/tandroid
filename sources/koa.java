// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class koa extends jf9 {
    public final /* synthetic */ eoa a;

    public koa(eoa eoaVar) {
        this.a = eoaVar;
    }

    @Override // jf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        if (!(view instanceof hra)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        hra hraVar = (hra) view;
        eoa eoaVar = this.a;
        eoaVar.n.getClass();
        int S = RecyclerView.S(hraVar);
        int i = eoaVar.r.J;
        hraVar.b0 = S < i;
        int i2 = S % i;
        hraVar.W = i2 == 0;
        hraVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
