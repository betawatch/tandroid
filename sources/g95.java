// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g95 extends db9 {
    @Override // db9
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        RecyclerView.S(view);
        if (lb5.u5) {
            rect.set(0, hl.M(4.0f), 0, hl.M(4.0f));
        } else {
            rect.set(hl.M(4.0f), 0, hl.M(4.0f), 0);
        }
    }
}
