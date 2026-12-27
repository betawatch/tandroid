// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class j9h {
    public static pme a(View view, rme rmeVar) {
        pme pmeVar = rmeVar.b;
        if (pmeVar != null) {
            return pmeVar;
        }
        View rootView = view.getRootView();
        if (view == rootView) {
            no6.j("Cannot add OnPostDrawListener to root view");
            return null;
        }
        if (!(rootView instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) rootView;
        pme pmeVar2 = (pme) viewGroup.getTag(R.id.tag_view_on_post_draw_root_state);
        if (pmeVar2 == null) {
            dd ddVar = new dd(viewGroup.getContext());
            pme pmeVar3 = new pme(ddVar);
            viewGroup.setTag(R.id.tag_view_on_post_draw_root_state, pmeVar3);
            if (viewGroup instanceof FrameLayout) {
                viewGroup.addView(ddVar, new FrameLayout.LayoutParams(1, 1, 17));
            } else {
                viewGroup.addView(ddVar, new ViewGroup.LayoutParams(1, 1));
            }
            pmeVar2 = pmeVar3;
        }
        rmeVar.b = pmeVar2;
        return pmeVar2;
    }
}
