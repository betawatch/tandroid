// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class fsc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        esc a;
        gsc gscVar = (gsc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (gscVar == null || (a = zdf.a(view, gscVar)) == null) {
            return;
        }
        ArrayList arrayList = gscVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rh9) a.a.b).add((e45) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        esc escVar;
        gsc gscVar = (gsc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (gscVar == null || (escVar = gscVar.b) == null) {
            return;
        }
        ArrayList arrayList = gscVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rh9) escVar.a.b).remove((e45) obj);
        }
        gscVar.b = null;
    }
}
