// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class tlc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        slc a;
        ulc ulcVar = (ulc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (ulcVar == null || (a = g7f.a(view, ulcVar)) == null) {
            return;
        }
        ArrayList arrayList = ulcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gc9) a.a.b).add((e05) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        slc slcVar;
        ulc ulcVar = (ulc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (ulcVar == null || (slcVar = ulcVar.b) == null) {
            return;
        }
        ArrayList arrayList = ulcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gc9) slcVar.a.b).remove((e05) obj);
        }
        ulcVar.b = null;
    }
}
