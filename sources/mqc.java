// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class mqc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        lqc a;
        nqc nqcVar = (nqc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (nqcVar == null || (a = ccf.a(view, nqcVar)) == null) {
            return;
        }
        ArrayList arrayList = nqcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ug9) a.a.b).add((p35) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        lqc lqcVar;
        nqc nqcVar = (nqc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (nqcVar == null || (lqcVar = nqcVar.b) == null) {
            return;
        }
        ArrayList arrayList = nqcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ug9) lqcVar.a.b).remove((p35) obj);
        }
        nqcVar.b = null;
    }
}
