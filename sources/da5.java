// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
