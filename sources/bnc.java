// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
