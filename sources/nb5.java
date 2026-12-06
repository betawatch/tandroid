// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nb5 extends oe9 {
    @Override // oe9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        RecyclerView.S(view);
        if (td5.q5) {
            rect.set(0, ul.M(4.0f), 0, ul.M(4.0f));
        } else {
            rect.set(ul.M(4.0f), 0, ul.M(4.0f), 0);
        }
    }
}
