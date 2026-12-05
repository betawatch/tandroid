// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hb5 extends ee9 {
    @Override // ee9
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        RecyclerView.S(view);
        if (nd5.q5) {
            rect.set(0, pl.M(4.0f), 0, pl.M(4.0f));
        } else {
            rect.set(pl.M(4.0f), 0, pl.M(4.0f), 0);
        }
    }
}
