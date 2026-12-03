// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ia5 extends zc9 {
    public final /* synthetic */ fd5 a;

    public ia5(fd5 fd5Var) {
        this.a = fd5Var;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            ad5 ad5Var = this.a.E1;
            int i = ad5Var.H;
            if (S < i || S >= ad5Var.I) {
                return;
            }
            int i2 = S - i;
            int i3 = fd5.q5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = pl.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = pl.M(2.0f);
            } else {
                rect.left = pl.M(1.0f);
            }
        }
    }
}
