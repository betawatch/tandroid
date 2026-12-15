// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nd5 extends lg9 {
    @Override // lg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        RecyclerView.T(view);
        if (sf5.q5) {
            rect.set(0, bm.M(4.0f), 0, bm.M(4.0f));
        } else {
            rect.set(bm.M(4.0f), 0, bm.M(4.0f), 0);
        }
    }
}
