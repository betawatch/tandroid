// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pd5 extends og9 {
    @Override // og9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        RecyclerView.T(view);
        if (uf5.q5) {
            rect.set(0, bm.M(4.0f), 0, bm.M(4.0f));
        } else {
            rect.set(bm.M(4.0f), 0, bm.M(4.0f), 0);
        }
    }
}
