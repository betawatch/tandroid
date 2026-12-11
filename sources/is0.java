// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class is0 extends jf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps0 b;

    public /* synthetic */ is0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override // jf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        byte b = this.a;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof hra)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    hra hraVar = (hra) view;
                    ps0Var.f.getClass();
                    int S = RecyclerView.S(hraVar);
                    int i = ps0Var.h.J;
                    hraVar.b0 = S < i;
                    int i2 = S % i;
                    hraVar.W = i2 == 0;
                    hraVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof hra)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    hra hraVar2 = (hra) view;
                    ps0Var.r.getClass();
                    int S2 = RecyclerView.S(hraVar2);
                    int i3 = ps0Var.s.J;
                    hraVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    hraVar2.W = i4 == 0;
                    hraVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
