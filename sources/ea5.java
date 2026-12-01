// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ea5 extends hc9 {
    @Override // hc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        RecyclerView.S(view);
        if (jc5.q5) {
            rect.set(0, gl.M(4.0f), 0, gl.M(4.0f));
        } else {
            rect.set(gl.M(4.0f), 0, gl.M(4.0f), 0);
        }
    }
}
