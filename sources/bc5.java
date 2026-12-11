// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bc5 extends jf9 {
    public final /* synthetic */ xe5 a;

    public bc5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override // jf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            se5 se5Var = this.a.E1;
            int i = se5Var.H;
            if (S < i || S >= se5Var.I) {
                return;
            }
            int i2 = S - i;
            int i3 = xe5.q5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = am.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = am.M(2.0f);
            } else {
                rect.left = am.M(1.0f);
            }
        }
    }
}
