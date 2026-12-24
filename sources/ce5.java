// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ce5 extends mi9 {
    @Override // mi9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        RecyclerView.U(view);
        if (jg5.q5) {
            rect.set(0, bm.M(4.0f), 0, bm.M(4.0f));
        } else {
            rect.set(bm.M(4.0f), 0, bm.M(4.0f), 0);
        }
    }
}
