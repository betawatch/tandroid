// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class cqc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        bqc a;
        dqc dqcVar = (dqc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (dqcVar == null || (a = ubf.a(view, dqcVar)) == null) {
            return;
        }
        ArrayList arrayList = dqcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lg9) a.a.b).add((p35) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        bqc bqcVar;
        dqc dqcVar = (dqc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (dqcVar == null || (bqcVar = dqcVar.b) == null) {
            return;
        }
        ArrayList arrayList = dqcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lg9) bqcVar.a.b).remove((p35) obj);
        }
        dqcVar.b = null;
    }
}
