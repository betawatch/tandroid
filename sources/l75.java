// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l75 extends x99 {
    public final /* synthetic */ ha5 a;

    public l75(ha5 ha5Var) {
        this.a = ha5Var;
    }

    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            ca5 ca5Var = this.a.I1;
            int i = ca5Var.H;
            if (S < i || S >= ca5Var.I) {
                return;
            }
            int i2 = S - i;
            int i3 = ha5.u5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = gl.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = gl.M(2.0f);
            } else {
                rect.left = gl.M(1.0f);
            }
        }
    }
}
