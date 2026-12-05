// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class lpc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        kpc a;
        mpc mpcVar = (mpc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (mpcVar == null || (a = bbf.a(view, mpcVar)) == null) {
            return;
        }
        ArrayList arrayList = mpcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gf9) a.a.b).add((e25) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        kpc kpcVar;
        mpc mpcVar = (mpc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (mpcVar == null || (kpcVar = mpcVar.b) == null) {
            return;
        }
        ArrayList arrayList = mpcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gf9) kpcVar.a.b).remove((e25) obj);
        }
        mpcVar.b = null;
    }
}
