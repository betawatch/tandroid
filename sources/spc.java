// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class spc implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        rpc a;
        tpc tpcVar = (tpc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (tpcVar == null || (a = hbf.a(view, tpcVar)) == null) {
            return;
        }
        ArrayList arrayList = tpcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qf9) a.a.b).add((k25) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        rpc rpcVar;
        tpc tpcVar = (tpc) view.getTag(R.id.tag_view_on_post_draw_state);
        if (tpcVar == null || (rpcVar = tpcVar.b) == null) {
            return;
        }
        ArrayList arrayList = tpcVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qf9) rpcVar.a.b).remove((k25) obj);
        }
        tpcVar.b = null;
    }
}
