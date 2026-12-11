// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sc5 extends jf9 {
    @Override // jf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        RecyclerView.S(view);
        if (xe5.q5) {
            rect.set(0, am.M(4.0f), 0, am.M(4.0f));
        } else {
            rect.set(am.M(4.0f), 0, am.M(4.0f), 0);
        }
    }
}
