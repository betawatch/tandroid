// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class da5 extends ic9 {
    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        RecyclerView.S(view);
        if (jc5.q5) {
            rect.set(0, gl.M(4.0f), 0, gl.M(4.0f));
        } else {
            rect.set(gl.M(4.0f), 0, gl.M(4.0f), 0);
        }
    }
}
