// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class o3d implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        n3d a;
        p3d p3dVar = (p3d) view.getTag(R.id.tag_view_on_post_draw_state);
        if (p3dVar == null || (a = dqf.a(view, p3dVar)) == null) {
            return;
        }
        ArrayList arrayList = p3dVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hp9) a.a.c).add((aa5) obj);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        n3d n3dVar;
        p3d p3dVar = (p3d) view.getTag(R.id.tag_view_on_post_draw_state);
        if (p3dVar == null || (n3dVar = p3dVar.b) == null) {
            return;
        }
        ArrayList arrayList = p3dVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hp9) n3dVar.a.c).remove((aa5) obj);
        }
        p3dVar.b = null;
    }
}
