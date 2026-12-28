// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class tef implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        sef a;
        uef uefVar = (uef) view.getTag(R.id.tag_view_on_post_draw_state);
        if (uefVar == null || (a = u1i.a(view, uefVar)) == null) {
            return;
        }
        ArrayList arrayList = uefVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wg9) a.a.c).add((u55) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        sef sefVar;
        uef uefVar = (uef) view.getTag(R.id.tag_view_on_post_draw_state);
        if (uefVar == null || (sefVar = uefVar.b) == null) {
            return;
        }
        ArrayList arrayList = uefVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wg9) sefVar.a.c).remove((u55) obj);
        }
        uefVar.b = null;
    }
}
