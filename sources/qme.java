// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qme implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        pme a;
        rme rmeVar = (rme) view.getTag(R.id.tag_view_on_post_draw_state);
        if (rmeVar == null || (a = j9h.a(view, rmeVar)) == null) {
            return;
        }
        ArrayList arrayList = rmeVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cp9) a.a.c).add((v95) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        pme pmeVar;
        rme rmeVar = (rme) view.getTag(R.id.tag_view_on_post_draw_state);
        if (rmeVar == null || (pmeVar = rmeVar.b) == null) {
            return;
        }
        ArrayList arrayList = rmeVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cp9) pmeVar.a.c).remove((v95) obj);
        }
        rmeVar.b = null;
    }
}
