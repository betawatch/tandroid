// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qd5 extends pg9 {
    @Override // pg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        RecyclerView.T(view);
        if (vf5.q5) {
            rect.set(0, bm.M(4.0f), 0, bm.M(4.0f));
        } else {
            rect.set(bm.M(4.0f), 0, bm.M(4.0f), 0);
        }
    }
}
