// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class li5 extends mn9 {
    @Override // mn9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        RecyclerView.U(view);
        if (rk5.t5) {
            rect.set(0, cm.M(4.0f), 0, cm.M(4.0f));
        } else {
            rect.set(cm.M(4.0f), 0, cm.M(4.0f), 0);
        }
    }
}
