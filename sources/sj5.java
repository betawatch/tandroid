// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sj5 extends fp9 {
    @Override // fp9
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        RecyclerView.U(view);
        if (yl5.t5) {
            rect.set(0, cn.M(4.0f), 0, cn.M(4.0f));
        } else {
            rect.set(cn.M(4.0f), 0, cn.M(4.0f), 0);
        }
    }
}
