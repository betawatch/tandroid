// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class bnc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        anc a;
        cnc cncVar = (cnc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (cncVar == null || (a = k8f.a(view, cncVar)) == null) {
            return;
        }
        ArrayList arrayList = cncVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ld9) a.a.b).add((a15) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        anc ancVar;
        cnc cncVar = (cnc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (cncVar == null || (ancVar = cncVar.b) == null) {
            return;
        }
        ArrayList arrayList = cncVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ld9) ancVar.a.b).remove((a15) obj);
        }
        cncVar.b = null;
    }
}
