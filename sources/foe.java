// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class foe implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        eoe a;
        goe goeVar = (goe) view.getTag(R.id.tag_view_on_post_draw_state);
        if (goeVar == null || (a = xah.a(view, goeVar)) == null) {
            return;
        }
        ArrayList arrayList = goeVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bq9) a.a.c).add((w95) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        eoe eoeVar;
        goe goeVar = (goe) view.getTag(R.id.tag_view_on_post_draw_state);
        if (goeVar == null || (eoeVar = goeVar.b) == null) {
            return;
        }
        ArrayList arrayList = goeVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bq9) eoeVar.a.c).remove((w95) obj);
        }
        goeVar.b = null;
    }
}
