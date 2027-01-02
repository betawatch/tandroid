// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class tqf implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        sqf a;
        uqf uqfVar = (uqf) view.getTag(R.id.tag_view_on_post_draw_state);
        if (uqfVar == null || (a = dfi.a(view, uqfVar)) == null) {
            return;
        }
        ArrayList arrayList = uqfVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((l99) a.a.b).add((f15) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        sqf sqfVar;
        uqf uqfVar = (uqf) view.getTag(R.id.tag_view_on_post_draw_state);
        if (uqfVar == null || (sqfVar = uqfVar.b) == null) {
            return;
        }
        ArrayList arrayList = uqfVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((l99) sqfVar.a.b).remove((f15) obj);
        }
        uqfVar.b = null;
    }
}
