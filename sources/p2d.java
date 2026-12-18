// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class p2d implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        o2d a;
        q2d q2dVar = (q2d) view.getTag(R.id.tag_view_on_post_draw_state);
        if (q2dVar == null || (a = yof.a(view, q2dVar)) == null) {
            return;
        }
        ArrayList arrayList = q2dVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oo9) a.a.b).add((t85) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        o2d o2dVar;
        q2d q2dVar = (q2d) view.getTag(R.id.tag_view_on_post_draw_state);
        if (q2dVar == null || (o2dVar = q2dVar.b) == null) {
            return;
        }
        ArrayList arrayList = q2dVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oo9) o2dVar.a.b).remove((t85) obj);
        }
        q2dVar.b = null;
    }
}
