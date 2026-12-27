// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qi5 extends ao9 {
    public final /* synthetic */ nl5 a;

    public qi5(nl5 nl5Var) {
        this.a = nl5Var;
    }

    @Override // ao9
    public final void d(Rect rect, View view, RecyclerView recyclerView, no9 no9Var) {
        int U = RecyclerView.U(view);
        if (U >= 0) {
            rect.setEmpty();
            il5 il5Var = this.a.H1;
            int i = il5Var.K;
            if (U < i || U >= il5Var.L) {
                return;
            }
            int i2 = U - i;
            int i3 = nl5.t5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = an.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = an.M(2.0f);
            } else {
                rect.left = an.M(1.0f);
            }
        }
    }
}
