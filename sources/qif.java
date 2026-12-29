// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class qif implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        pif a;
        rif rifVar = (rif) view.getTag(R.id.tag_view_on_post_draw_state);
        if (rifVar == null || (a = m5i.a(view, rifVar)) == null) {
            return;
        }
        ArrayList arrayList = rifVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oi9) a.a.c).add((v55) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        pif pifVar;
        rif rifVar = (rif) view.getTag(R.id.tag_view_on_post_draw_state);
        if (rifVar == null || (pifVar = rifVar.b) == null) {
            return;
        }
        ArrayList arrayList = rifVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oi9) pifVar.a.c).remove((v55) obj);
        }
        rifVar.b = null;
    }
}
