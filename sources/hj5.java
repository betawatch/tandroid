// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hj5 extends ao9 {
    @Override // ao9
    public final void d(Rect rect, View view, RecyclerView recyclerView, no9 no9Var) {
        RecyclerView.U(view);
        if (nl5.t5) {
            rect.set(0, an.M(4.0f), 0, an.M(4.0f));
        } else {
            rect.set(an.M(4.0f), 0, an.M(4.0f), 0);
        }
    }
}
