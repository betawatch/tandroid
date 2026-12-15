// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class hsc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        gsc a;
        isc iscVar = (isc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (iscVar == null || (a = bef.a(view, iscVar)) == null) {
            return;
        }
        ArrayList arrayList = iscVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((th9) a.a.b).add((g45) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        gsc gscVar;
        isc iscVar = (isc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (iscVar == null || (gscVar = iscVar.b) == null) {
            return;
        }
        ArrayList arrayList = iscVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((th9) gscVar.a.b).remove((g45) obj);
        }
        iscVar.b = null;
    }
}
