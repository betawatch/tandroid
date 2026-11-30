// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c85 extends x99 {
    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        RecyclerView.S(view);
        if (ha5.u5) {
            rect.set(0, gl.M(4.0f), 0, gl.M(4.0f));
        } else {
            rect.set(gl.M(4.0f), 0, gl.M(4.0f), 0);
        }
    }
}
