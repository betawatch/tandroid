// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class dqf {
    public static n3d a(View view, p3d p3dVar) {
        n3d n3dVar = p3dVar.b;
        if (n3dVar != null) {
            return n3dVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            to6.k("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        n3d n3dVar2 = (n3d) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (n3dVar2 == null) {
            dd ddVar = new dd(viewGroup.getContext());
            n3d n3dVar3 = new n3d(ddVar);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, n3dVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(ddVar, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(ddVar, new ViewGroup.LayoutParams(1, 1));
            }
            n3dVar2 = n3dVar3;
        }
        p3dVar.b = n3dVar2;
        return n3dVar2;
    }
}
