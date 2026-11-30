// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class lkc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        kkc a;
        mkc mkcVar = (mkc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (mkcVar == null || (a = l5f.a(view, mkcVar)) == null) {
            return;
        }
        ArrayList arrayList = mkcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((za9) a.a.b).add((jz4) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        kkc kkcVar;
        mkc mkcVar = (mkc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (mkcVar == null || (kkcVar = mkcVar.b) == null) {
            return;
        }
        ArrayList arrayList = mkcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((za9) kkcVar.a.b).remove((jz4) obj);
        }
        mkcVar.b = null;
    }
}
