// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class dsc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        csc a;
        esc escVar = (esc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (escVar == null || (a = xdf.a(view, escVar)) == null) {
            return;
        }
        ArrayList arrayList = escVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qh9) a.a.b).add((d45) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        csc cscVar;
        esc escVar = (esc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (escVar == null || (cscVar = escVar.b) == null) {
            return;
        }
        ArrayList arrayList = escVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qh9) cscVar.a.b).remove((d45) obj);
        }
        escVar.b = null;
    }
}
