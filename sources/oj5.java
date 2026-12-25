// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oj5 extends fo9 {
    @Override // fo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        RecyclerView.U(view);
        if (ul5.t5) {
            rect.set(0, cn.M(4.0f), 0, cn.M(4.0f));
        } else {
            rect.set(cn.M(4.0f), 0, cn.M(4.0f), 0);
        }
    }
}
