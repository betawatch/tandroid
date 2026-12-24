// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ovc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        nvc a;
        pvc pvcVar = (pvc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (pvcVar == null || (a = hhf.a(view, pvcVar)) == null) {
            return;
        }
        ArrayList arrayList = pvcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oj9) a.a.b).add((p45) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        nvc nvcVar;
        pvc pvcVar = (pvc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (pvcVar == null || (nvcVar = pvcVar.b) == null) {
            return;
        }
        ArrayList arrayList = pvcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oj9) nvcVar.a.b).remove((p45) obj);
        }
        pvcVar.b = null;
    }
}
