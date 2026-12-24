// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class lrf {
    public static y4d a(View view, a5d a5dVar) {
        y4d y4dVar = a5dVar.b;
        if (y4dVar != null) {
            return y4dVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            wo6.j("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        y4d y4dVar2 = (y4d) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (y4dVar2 == null) {
            dd ddVar = new dd(viewGroup.getContext());
            y4d y4dVar3 = new y4d(ddVar);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, y4dVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(ddVar, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(ddVar, new ViewGroup.LayoutParams(1, 1));
            }
            y4dVar2 = y4dVar3;
        }
        a5dVar.b = y4dVar2;
        return y4dVar2;
    }
}
