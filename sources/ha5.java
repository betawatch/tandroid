// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ha5 extends zc9 {
    public final /* synthetic */ ed5 a;

    public ha5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            zc5 zc5Var = this.a.E1;
            int i = zc5Var.H;
            if (S < i || S >= zc5Var.I) {
                return;
            }
            int i2 = S - i;
            int i3 = ed5.q5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = ol.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = ol.M(2.0f);
            } else {
                rect.left = ol.M(1.0f);
            }
        }
    }
}
