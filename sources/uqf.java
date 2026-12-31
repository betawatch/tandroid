// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class uqf implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        tqf a;
        vqf vqfVar = (vqf) view.getTag(R.id.tag_view_on_post_draw_state);
        if (vqfVar == null || (a = oei.a(view, vqfVar)) == null) {
            return;
        }
        ArrayList arrayList = vqfVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ed9) a.a.b).add((b35) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        tqf tqfVar;
        vqf vqfVar = (vqf) view.getTag(R.id.tag_view_on_post_draw_state);
        if (vqfVar == null || (tqfVar = vqfVar.b) == null) {
            return;
        }
        ArrayList arrayList = vqfVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ed9) tqfVar.a.b).remove((b35) obj);
        }
        vqfVar.b = null;
    }
}
